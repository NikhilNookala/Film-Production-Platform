import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';

const ShotList = () => {
  const { projectId } = useParams();
  const [scenes, setScenes] = useState([]);

  useEffect(() => {
    fetchScenes();
  }, [projectId]);

  const fetchScenes = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/scenes`);
      setScenes(response.data);
    } catch (error) {
      console.error('Error fetching scenes:', error);
    }
  };

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold text-gray-900 mb-8">Shot List</h1>

      <div className="card">
        <p className="text-gray-600">
          Shot list functionality - Select scenes to view and manage shots
        </p>
      </div>
    </div>
  );
};

export default ShotList;
