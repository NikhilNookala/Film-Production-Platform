import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiUsers, FiMapPin, FiPackage, FiFilm, FiCamera, FiTrendingUp } from 'react-icons/fi';

const ProjectDashboard = () => {
  const { projectId } = useParams();
  const [dashboard, setDashboard] = useState(null);

  useEffect(() => {
    fetchDashboard();
  }, [projectId]);

  const fetchDashboard = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/dashboard`);
      setDashboard(response.data);
    } catch (error) {
      console.error('Error fetching dashboard:', error);
    }
  };

  if (!dashboard) {
    return <div className="p-8">Loading...</div>;
  }

  const stats = [
    {
      name: 'Scenes',
      value: `${dashboard.completedScenes}/${dashboard.totalScenes}`,
      icon: FiFilm,
      color: 'bg-blue-500'
    },
    {
      name: 'Shots',
      value: `${dashboard.completedShots}/${dashboard.totalShots}`,
      icon: FiCamera,
      color: 'bg-purple-500'
    },
    {
      name: 'Crew Members',
      value: dashboard.crewMembers,
      icon: FiUsers,
      color: 'bg-green-500'
    },
    {
      name: 'Locations',
      value: dashboard.locations,
      icon: FiMapPin,
      color: 'bg-yellow-500'
    },
    {
      name: 'Equipment',
      value: dashboard.equipment,
      icon: FiPackage,
      color: 'bg-red-500'
    },
    {
      name: 'Budget',
      value: `$${dashboard.budget}`,
      icon: FiTrendingUp,
      color: 'bg-indigo-500'
    }
  ];

  const sceneProgress = dashboard.totalScenes > 0
    ? ((dashboard.completedScenes / dashboard.totalScenes) * 100).toFixed(1)
    : 0;

  const shotProgress = dashboard.totalShots > 0
    ? ((dashboard.completedShots / dashboard.totalShots) * 100).toFixed(1)
    : 0;

  return (
    <div className="p-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-900">{dashboard.projectTitle}</h1>
        <p className="text-gray-600 mt-1">Status: {dashboard.status.replace('_', ' ')}</p>
      </div>

      {/* Stats Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mb-8">
        {stats.map((stat) => (
          <div key={stat.name} className="card">
            <div className="flex items-center">
              <div className={`${stat.color} p-3 rounded-lg text-white mr-4`}>
                <stat.icon className="text-2xl" />
              </div>
              <div>
                <p className="text-sm text-gray-600">{stat.name}</p>
                <p className="text-2xl font-bold">{stat.value}</p>
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* Progress Bars */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="card">
          <h3 className="font-semibold mb-4">Scene Progress</h3>
          <div className="w-full bg-gray-200 rounded-full h-4 mb-2">
            <div
              className="bg-blue-600 h-4 rounded-full transition-all"
              style={{ width: `${sceneProgress}%` }}
            />
          </div>
          <p className="text-sm text-gray-600">{sceneProgress}% Complete</p>
        </div>

        <div className="card">
          <h3 className="font-semibold mb-4">Shot Progress</h3>
          <div className="w-full bg-gray-200 rounded-full h-4 mb-2">
            <div
              className="bg-purple-600 h-4 rounded-full transition-all"
              style={{ width: `${shotProgress}%` }}
            />
          </div>
          <p className="text-sm text-gray-600">{shotProgress}% Complete</p>
        </div>
      </div>
    </div>
  );
};

export default ProjectDashboard;
