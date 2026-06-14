import SearchIcon from '@mui/icons-material/Search';
import { Box, InputAdornment, MenuItem, TextField } from '@mui/material';

type Props = {
  search?: string;
  onSearch?: (value: string) => void;
  status?: string;
  statuses?: string[];
  onStatus?: (value: string) => void;
};

export function DataToolbar({ search = '', onSearch, status = '', statuses, onStatus }: Props) {
  return (
    <Box sx={{ display: 'flex', gap: 2, mb: 2, flexWrap: 'wrap' }}>
      {onSearch && (
        <TextField
          size="small"
          value={search}
          onChange={(event) => onSearch(event.target.value)}
          placeholder="Search"
          InputProps={{ startAdornment: <InputAdornment position="start"><SearchIcon /></InputAdornment> }}
          sx={{ minWidth: 280 }}
        />
      )}
      {statuses && onStatus && (
        <TextField select size="small" label="Status" value={status} onChange={(event) => onStatus(event.target.value)} sx={{ minWidth: 180 }}>
          <MenuItem value="">All</MenuItem>
          {statuses.map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}
        </TextField>
      )}
    </Box>
  );
}
