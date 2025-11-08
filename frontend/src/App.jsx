import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { useAuth } from './context/AuthContext';
import Layout from './components/Layout';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import ProjectDashboard from './pages/ProjectDashboard';
import CrewManagement from './pages/CrewManagement';
import LocationScout from './pages/LocationScout';
import EquipmentTracker from './pages/EquipmentTracker';
import ScriptBreakdown from './pages/ScriptBreakdown';
import ShotList from './pages/ShotList';
import CallSheets from './pages/CallSheets';
import ProductionReports from './pages/ProductionReports';
import ShootingSchedule from './pages/ShootingSchedule';
import ProjectSettings from './pages/ProjectSettings';

const PrivateRoute = ({ children }) => {
  const { isAuthenticated, loading } = useAuth();

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="text-xl">Loading...</div>
      </div>
    );
  }

  return isAuthenticated ? children : <Navigate to="/login" />;
};

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

        <Route
          path="/"
          element={
            <PrivateRoute>
              <Layout />
            </PrivateRoute>
          }
        >
          <Route index element={<Dashboard />} />
          <Route path="projects/:projectId" element={<ProjectDashboard />} />
          <Route path="projects/:projectId/crew" element={<CrewManagement />} />
          <Route path="projects/:projectId/locations" element={<LocationScout />} />
          <Route path="projects/:projectId/equipment" element={<EquipmentTracker />} />
          <Route path="projects/:projectId/scenes" element={<ScriptBreakdown />} />
          <Route path="projects/:projectId/shots" element={<ShotList />} />
          <Route path="projects/:projectId/call-sheets" element={<CallSheets />} />
          <Route path="projects/:projectId/reports" element={<ProductionReports />} />
          <Route path="projects/:projectId/schedule" element={<ShootingSchedule />} />
          <Route path="projects/:projectId/settings" element={<ProjectSettings />} />
        </Route>
      </Routes>
    </Router>
  );
}

export default App;
