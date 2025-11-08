import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus } from 'react-icons/fi';

const EquipmentTracker = () => {
  const { projectId } = useParams();
  const [equipment, setEquipment] = useState([]);

  useEffect(() => {
    fetchEquipment();
  }, [projectId]);

  const fetchEquipment = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/equipment`);
      setEquipment(response.data);
    } catch (error) {
      console.error('Error fetching equipment:', error);
    }
  };

  return (
    <div className="p-8">
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Equipment Tracker</h1>
        <button className="btn btn-primary flex items-center">
          <FiPlus className="mr-2" />
          Add Equipment
        </button>
      </div>

      <div className="card">
        <table className="w-full">
          <thead>
            <tr className="border-b">
              <th className="text-left py-3 px-4">Name</th>
              <th className="text-left py-3 px-4">Category</th>
              <th className="text-left py-3 px-4">Quantity</th>
              <th className="text-left py-3 px-4">Status</th>
            </tr>
          </thead>
          <tbody>
            {equipment.map((item) => (
              <tr key={item.id} className="border-b last:border-0">
                <td className="py-3 px-4 font-medium">{item.name}</td>
                <td className="py-3 px-4">{item.category}</td>
                <td className="py-3 px-4">{item.quantity}</td>
                <td className="py-3 px-4">
                  <span className={`px-2 py-1 rounded text-xs ${
                    item.status === 'AVAILABLE' ? 'bg-green-100 text-green-800' :
                    item.status === 'IN_USE' ? 'bg-blue-100 text-blue-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {item.status}
                  </span>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

        {equipment.length === 0 && (
          <div className="text-center py-8 text-gray-500">
            No equipment added yet
          </div>
        )}
      </div>
    </div>
  );
};

export default EquipmentTracker;
