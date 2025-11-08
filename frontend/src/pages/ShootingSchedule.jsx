import { useParams } from 'react-router-dom';

const ShootingSchedule = () => {
  const { projectId } = useParams();

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold text-gray-900 mb-8">Shooting Schedule</h1>

      <div className="card">
        <div className="text-center py-12">
          <p className="text-gray-600 mb-4">
            Calendar view for shooting schedule
          </p>
          <p className="text-sm text-gray-500">
            Integrate FullCalendar to display call sheets and production days
          </p>
        </div>
      </div>
    </div>
  );
};

export default ShootingSchedule;
