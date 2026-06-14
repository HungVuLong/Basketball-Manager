import AccountCircleIcon from '@mui/icons-material/AccountCircle';
import GroupsIcon from '@mui/icons-material/Groups';
import HomeIcon from '@mui/icons-material/Home';
import LogoutIcon from '@mui/icons-material/Logout';
import PaymentsIcon from '@mui/icons-material/Payments';
import PeopleIcon from '@mui/icons-material/People';
import SportsBasketballIcon from '@mui/icons-material/SportsBasketball';
import TaskAltIcon from '@mui/icons-material/TaskAlt';
import {
  AppBar,
  Box,
  Divider,
  Drawer,
  IconButton,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Toolbar,
  Tooltip,
  Typography
} from '@mui/material';
import { NavLink, Outlet, useNavigate } from 'react-router-dom';

const width = 252;
const items = [
  { label: 'Dashboard', to: '/', icon: <HomeIcon /> },
  { label: 'Students', to: '/students', icon: <GroupsIcon /> },
  { label: 'Employees', to: '/employees', icon: <PeopleIcon /> },
  { label: 'Classes', to: '/classes', icon: <SportsBasketballIcon /> },
  { label: 'Attendance', to: '/attendance', icon: <TaskAltIcon /> },
  { label: 'Payments', to: '/payments', icon: <PaymentsIcon /> }
];

export function AppLayout() {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem('bm_user') ?? '{}');

  const logout = () => {
    localStorage.removeItem('bm_token');
    localStorage.removeItem('bm_user');
    navigate('/login', { replace: true });
  };

  return (
    <Box sx={{ display: 'flex', minHeight: '100vh' }}>
      <AppBar position="fixed" elevation={0} sx={{ zIndex: (theme) => theme.zIndex.drawer + 1 }}>
        <Toolbar>
          <SportsBasketballIcon sx={{ mr: 1.5 }} />
          <Typography variant="h6" sx={{ flexGrow: 1 }}>Basketball Manager</Typography>
          <AccountCircleIcon sx={{ mr: 1 }} />
          <Typography sx={{ display: { xs: 'none', sm: 'block' }, mr: 1 }}>{user.username}</Typography>
          <Tooltip title="Sign out">
            <IconButton color="inherit" onClick={logout}>
              <LogoutIcon />
            </IconButton>
          </Tooltip>
        </Toolbar>
      </AppBar>
      <Drawer
        variant="permanent"
        sx={{ width, flexShrink: 0, display: { xs: 'none', md: 'block' }, [`& .MuiDrawer-paper`]: { width } }}
      >
        <Toolbar />
        <Divider />
        <List sx={{ px: 1 }}>
          {items.map((item) => (
            <ListItemButton
              key={item.to}
              component={NavLink}
              to={item.to}
              sx={{ borderRadius: 1, mb: 0.5, '&.active': { bgcolor: 'primary.main', color: 'white' } }}
            >
              <ListItemIcon sx={{ color: 'inherit', minWidth: 40 }}>{item.icon}</ListItemIcon>
              <ListItemText primary={item.label} />
            </ListItemButton>
          ))}
        </List>
      </Drawer>
      <Box component="main" sx={{ flexGrow: 1, p: { xs: 2, md: 3 }, width: { md: `calc(100% - ${width}px)` } }}>
        <Toolbar />
        <Outlet />
      </Box>
    </Box>
  );
}
