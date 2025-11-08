import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus } from 'react-icons/fi';

const CallSheets = () => {
  const { projectId } = useParams();
  const [callSheets, setCallSheets] = useState([]);

  useEffect(() => {
    fetchCallSheets();
  }, [projectId]);

  const fetchCallSheets = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/call-sheets`);
      setCallSheets(response.data);
    } catch (error) {
      console.error('Error fetching call sheets:', error);
    }
  };

  return (
    <div className="p-8">
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Call Sheets</h1>
        <button className="btn btn-primary flex items-center">
          <FiPlus className="mr-2" />
          Create Call Sheet
        </button>
      </div>

      <div className="space-y-4">
        {callSheets.map((sheet) => (
          <div key={sheet.id} className="card">
            <div className="flex justify-between items-start">
              <div>
                <h3 className="font-bold text-lg">
                  {new Date(sheet.shootDate).toLocaleDateString()}
                </h3>
                <p className="text-gray-600 mt-1">Location: {sheet.location}</p>
                <div className="flex gap-4 mt-2 text-sm text-gray-500">
                  <span>Call Time: {sheet.callTime}</span>
                  {sheet.weather && <span>Weather: {sheet.weather}</span>}
                </div>
              </div>
              <button className="btn btn-secondary text-sm">
                Download PDF
              </button>
            </div>
          </div>
        ))}
      </div>

      {callSheets.length === 0 && (
        <div className="card text-center py-12">
          <p className="text-gray-500">No call sheets created yet</p>
        </div>
      )}
    </div>
  );
};

export default CallSheets;
