import { Box, Button, Typography } from '@mui/material';
import AddIcon from '@mui/icons-material/Add';

type Props = {
  title: string;
  actionLabel?: string;
  onAction?: () => void;
};

export function PageHeader({ title, actionLabel, onAction }: Props) {
  return (
    <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', gap: 2, mb: 2 }}>
      <Typography variant="h4">{title}</Typography>
      {actionLabel && (
        <Button startIcon={<AddIcon />} onClick={onAction}>
          {actionLabel}
        </Button>
      )}
    </Box>
  );
}
