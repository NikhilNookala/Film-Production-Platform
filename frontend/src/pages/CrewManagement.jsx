import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus, FiEdit2, FiTrash2 } from 'react-icons/fi';

const CrewManagement = () => {
  const { projectId } = useParams();
  const [crew, setCrew] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editingCrew, setEditingCrew] = useState(null);
  const [formData, setFormData] = useState({
    name: '',
    role: '',
    email: '',
    phone: '',
    notes: ''
  });

  useEffect(() => {
    fetchCrew();
  }, [projectId]);

  const fetchCrew = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/crew`);
      setCrew(response.data);
    } catch (error) {
      console.error('Error fetching crew:', error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingCrew) {
        await api.put(`/crew/${editingCrew.id}`, formData);
      } else {
        await api.post(`/projects/${projectId}/crew`, formData);
      }
      setShowModal(false);
      setEditingCrew(null);
      setFormData({ name: '', role: '', email: '', phone: '', notes: '' });
      fetchCrew();
    } catch (error) {
      console.error('Error saving crew member:', error);
    }
  };

  const handleDelete = async (id) => {
    if (confirm('Are you sure you want to delete this crew member?')) {
      try {
        await api.delete(`/crew/${id}`);
        fetchCrew();
      } catch (error) {
        console.error('Error deleting crew member:', error);
      }
    }
  };

  const handleEdit = (member) => {
    setEditingCrew(member);
    setFormData({
      name: member.name,
      role: member.role,
      email: member.email || '',
      phone: member.phone || '',
      notes: member.notes || ''
    });
    setShowModal(true);
  };

  return (
    <div className="p-8">
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Crew Management</h1>
        <button
          onClick={() => {
            setEditingCrew(null);
            setFormData({ name: '', role: '', email: '', phone: '', notes: '' });
            setShowModal(true);
          }}
          className="btn btn-primary flex items-center"
        >
          <FiPlus className="mr-2" />
          Add Crew Member
        </button>
      </div>

      <div className="card">
        <table className="w-full">
          <thead>
            <tr className="border-b">
              <th className="text-left py-3 px-4">Name</th>
              <th className="text-left py-3 px-4">Role</th>
              <th className="text-left py-3 px-4">Email</th>
              <th className="text-left py-3 px-4">Phone</th>
              <th className="text-right py-3 px-4">Actions</th>
            </tr>
          </thead>
          <tbody>
            {crew.map((member) => (
              <tr key={member.id} className="border-b last:border-0">
                <td className="py-3 px-4 font-medium">{member.name}</td>
                <td className="py-3 px-4">{member.role}</td>
                <td className="py-3 px-4">{member.email || '-'}</td>
                <td className="py-3 px-4">{member.phone || '-'}</td>
                <td className="py-3 px-4 text-right">
                  <button
                    onClick={() => handleEdit(member)}
                    className="text-blue-600 hover:text-blue-800 mr-3"
                  >
                    <FiEdit2 />
                  </button>
                  <button
                    onClick={() => handleDelete(member.id)}
                    className="text-red-600 hover:text-red-800"
                  >
                    <FiTrash2 />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

        {crew.length === 0 && (
          <div className="text-center py-8 text-gray-500">
            No crew members added yet
          </div>
        )}
      </div>

      {/* Modal */}
      {showModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-8 max-w-2xl w-full">
            <h2 className="text-2xl font-bold mb-6">
              {editingCrew ? 'Edit' : 'Add'} Crew Member
            </h2>

            <form onSubmit={handleSubmit} className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  Name *
                </label>
                <input
                  type="text"
                  className="input"
                  value={formData.name}
                  onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                  required
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  Role *
                </label>
                <input
                  type="text"
                  className="input"
                  value={formData.role}
                  onChange={(e) => setFormData({ ...formData, role: e.target.value })}
                  required
                />
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-2">
                    Email
                  </label>
                  <input
                    type="email"
                    className="input"
                    value={formData.email}
                    onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                  />
                </div>

                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-2">
                    Phone
                  </label>
                  <input
                    type="tel"
                    className="input"
                    value={formData.phone}
                    onChange={(e) => setFormData({ ...formData, phone: e.target.value })}
                  />
                </div>
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  Notes
                </label>
                <textarea
                  className="input"
                  rows={3}
                  value={formData.notes}
                  onChange={(e) => setFormData({ ...formData, notes: e.target.value })}
                />
              </div>

              <div className="flex gap-4 mt-6">
                <button type="submit" className="btn btn-primary flex-1">
                  {editingCrew ? 'Update' : 'Add'} Crew Member
                </button>
                <button
                  type="button"
                  onClick={() => {
                    setShowModal(false);
                    setEditingCrew(null);
                  }}
                  className="btn btn-secondary flex-1"
                >
                  Cancel
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default CrewManagement;
