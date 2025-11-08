import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus } from 'react-icons/fi';

const ProductionReports = () => {
  const { projectId } = useParams();
  const [reports, setReports] = useState([]);

  useEffect(() => {
    fetchReports();
  }, [projectId]);

  const fetchReports = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/reports`);
      setReports(response.data);
    } catch (error) {
      console.error('Error fetching reports:', error);
    }
  };

  return (
    <div className="p-8">
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Production Reports</h1>
        <button className="btn btn-primary flex items-center">
          <FiPlus className="mr-2" />
          Add Report
        </button>
      </div>

      <div className="space-y-4">
        {reports.map((report) => (
          <div key={report.id} className="card">
            <div className="flex justify-between items-start">
              <div className="flex-1">
                <h3 className="font-bold text-lg">
                  {new Date(report.date).toLocaleDateString()}
                </h3>
                <div className="grid grid-cols-2 gap-4 mt-3">
                  <div>
                    <p className="text-sm text-gray-600">Scenes Shot</p>
                    <p className="font-semibold">{report.scenesShot || 0}</p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600">Total Shots</p>
                    <p className="font-semibold">{report.totalShots || 0}</p>
                  </div>
                </div>
                {report.issues && (
                  <div className="mt-3">
                    <p className="text-sm text-gray-600">Issues:</p>
                    <p className="text-sm">{report.issues}</p>
                  </div>
                )}
                {report.notes && (
                  <div className="mt-2">
                    <p className="text-sm text-gray-600">Notes:</p>
                    <p className="text-sm">{report.notes}</p>
                  </div>
                )}
              </div>
            </div>
          </div>
        ))}
      </div>

      {reports.length === 0 && (
        <div className="card text-center py-12">
          <p className="text-gray-500">No production reports yet</p>
        </div>
      )}
    </div>
  );
};

export default ProductionReports;
