import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus } from 'react-icons/fi';

const ScriptBreakdown = () => {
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
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Script Breakdown</h1>
        <button className="btn btn-primary flex items-center">
          <FiPlus className="mr-2" />
          Add Scene
        </button>
      </div>

      <div className="space-y-4">
        {scenes.map((scene) => (
          <div key={scene.id} className="card">
            <div className="flex justify-between items-start">
              <div>
                <h3 className="font-bold text-lg">Scene {scene.sceneNumber}: {scene.title}</h3>
                <p className="text-gray-600 mt-1">{scene.description}</p>
                <div className="flex gap-4 mt-3 text-sm">
                  <span className="text-gray-500">{scene.intExt} - {scene.dayNight}</span>
                  <span className="text-gray-500">Location: {scene.location}</span>
                  {scene.pageCount && <span className="text-gray-500">{scene.pageCount} pages</span>}
                </div>
              </div>
              <span className={`px-3 py-1 rounded-full text-xs font-medium ${
                scene.status === 'COMPLETED' ? 'bg-green-100 text-green-800' :
                scene.status === 'IN_PROGRESS' ? 'bg-blue-100 text-blue-800' :
                'bg-gray-100 text-gray-800'
              }`}>
                {scene.status.replace('_', ' ')}
              </span>
            </div>
          </div>
        ))}
      </div>

      {scenes.length === 0 && (
        <div className="card text-center py-12">
          <p className="text-gray-500">No scenes added yet</p>
        </div>
      )}
    </div>
  );
};

export default ScriptBreakdown;
