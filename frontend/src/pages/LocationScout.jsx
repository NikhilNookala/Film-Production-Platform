import { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { FiPlus } from 'react-icons/fi';

const LocationScout = () => {
  const { projectId } = useParams();
  const [locations, setLocations] = useState([]);

  useEffect(() => {
    fetchLocations();
  }, [projectId]);

  const fetchLocations = async () => {
    try {
      const response = await api.get(`/projects/${projectId}/locations`);
      setLocations(response.data);
    } catch (error) {
      console.error('Error fetching locations:', error);
    }
  };

  return (
    <div className="p-8">
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Location Scout</h1>
        <button className="btn btn-primary flex items-center">
          <FiPlus className="mr-2" />
          Add Location
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {locations.map((location) => (
          <div key={location.id} className="card">
            <h3 className="font-bold text-lg mb-2">{location.name}</h3>
            <p className="text-gray-600 text-sm mb-2">{location.address}</p>
            {location.notes && (
              <p className="text-gray-500 text-sm">{location.notes}</p>
            )}
          </div>
        ))}
      </div>

      {locations.length === 0 && (
        <div className="card text-center py-12">
          <p className="text-gray-500">No locations added yet</p>
        </div>
      )}
    </div>
  );
};

export default LocationScout;
