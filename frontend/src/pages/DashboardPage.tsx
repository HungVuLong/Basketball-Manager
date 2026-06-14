import GroupsIcon from '@mui/icons-material/Groups';
import PaymentsIcon from '@mui/icons-material/Payments';
import PeopleIcon from '@mui/icons-material/People';
import SportsBasketballIcon from '@mui/icons-material/SportsBasketball';
import { Box, Paper, Stack, Typography } from '@mui/material';
import { PageHeader } from '../components/PageHeader';

const cards = [
  { label: 'Students', value: 'Active roster', icon: <GroupsIcon color="primary" /> },
  { label: 'Classes', value: 'Capacity tracking', icon: <SportsBasketballIcon color="primary" /> },
  { label: 'Employees', value: 'Coach and staff records', icon: <PeopleIcon color="primary" /> },
  { label: 'Payments', value: 'Outstanding fees', icon: <PaymentsIcon color="primary" /> }
];

export function DashboardPage() {
  return (
    <>
      <PageHeader title="Dashboard" />
      <Box sx={{ display: 'grid', gap: 2, gridTemplateColumns: { xs: '1fr', md: 'repeat(2, 1fr)', xl: 'repeat(4, 1fr)' } }}>
        {cards.map((card) => (
          <Box key={card.label}>
            <Paper sx={{ p: 2.5, borderRadius: 2 }}>
              <Stack direction="row" spacing={2} alignItems="center">
                {card.icon}
                <div>
                  <Typography variant="h6">{card.label}</Typography>
                  <Typography color="text.secondary">{card.value}</Typography>
                </div>
              </Stack>
            </Paper>
          </Box>
        ))}
      </Box>
    </>
  );
}
