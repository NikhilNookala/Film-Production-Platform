import { Outlet, Link, useNavigate, useParams } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import {
  FiHome, FiUsers, FiMapPin, FiPackage, FiFilm,
  FiCamera, FiFileText, FiCalendar, FiSettings, FiLogOut
} from 'react-icons/fi';

const Layout = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const { projectId } = useParams();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const projectNavigation = projectId
    ? [
        { name: 'Dashboard', path: `/projects/${projectId}`, icon: FiHome },
        { name: 'Crew', path: `/projects/${projectId}/crew`, icon: FiUsers },
        { name: 'Locations', path: `/projects/${projectId}/locations`, icon: FiMapPin },
        { name: 'Equipment', path: `/projects/${projectId}/equipment`, icon: FiPackage },
        { name: 'Scenes', path: `/projects/${projectId}/scenes`, icon: FiFilm },
        { name: 'Shots', path: `/projects/${projectId}/shots`, icon: FiCamera },
        { name: 'Call Sheets', path: `/projects/${projectId}/call-sheets`, icon: FiFileText },
        { name: 'Reports', path: `/projects/${projectId}/reports`, icon: FiFileText },
        { name: 'Schedule', path: `/projects/${projectId}/schedule`, icon: FiCalendar },
        { name: 'Settings', path: `/projects/${projectId}/settings`, icon: FiSettings },
      ]
    : [];

  return (
    <div className="min-h-screen flex">
      {/* Sidebar */}
      <aside className="w-64 bg-gray-900 text-white">
        <div className="p-6">
          <h1 className="text-2xl font-bold">FilmPro</h1>
          <p className="text-gray-400 text-sm mt-1">{user?.username}</p>
        </div>

        <nav className="mt-6">
          <Link
            to="/"
            className="flex items-center px-6 py-3 text-gray-300 hover:bg-gray-800 hover:text-white transition-colors"
          >
            <FiHome className="mr-3" />
            All Projects
          </Link>

          {projectId && (
            <>
              <div className="px-6 py-2 mt-4 text-xs font-semibold text-gray-400 uppercase">
                Project Menu
              </div>
              {projectNavigation.map((item) => (
                <Link
                  key={item.name}
                  to={item.path}
                  className="flex items-center px-6 py-3 text-gray-300 hover:bg-gray-800 hover:text-white transition-colors"
                >
                  <item.icon className="mr-3" />
                  {item.name}
                </Link>
              ))}
            </>
          )}
        </nav>

        <div className="absolute bottom-0 w-64 p-6">
          <button
            onClick={handleLogout}
            className="flex items-center w-full px-4 py-2 text-gray-300 hover:bg-gray-800 hover:text-white rounded-lg transition-colors"
          >
            <FiLogOut className="mr-3" />
            Logout
          </button>
        </div>
      </aside>

      {/* Main Content */}
      <main className="flex-1 overflow-auto">
        <Outlet />
      </main>
    </div>
  );
};

export default Layout;
