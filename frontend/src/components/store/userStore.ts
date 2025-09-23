import { create } from 'zustand';

interface UserProfile {
  fullName: string;
  email: string;
  phoneNumber: string;
}

interface UserState {
  profile: UserProfile | null;
  isLoading: boolean;
  fetchUserProfile: () => Promise<void>;
  clearUserProfile: () => void;
}

export const useUserStore = create<UserState>((set) => ({
  profile: null,
  isLoading: true,

  fetchUserProfile: async () => {
    set({ isLoading: true });
    try {
      const token = localStorage.getItem('jwt');
      const id = JSON.parse(localStorage.getItem('user'))?.id;

      if (!token) throw new Error('No JWT token found');
      const response = await fetch(`http://localhost:8080/api/v1/user/${id}`, {
        headers: { 'Authorization': `Bearer ${token}` },
      });
      if (!response.ok) throw new Error('Failed to fetch user profile');
      const data = await response.json();
      set({ profile: data, isLoading: false });
    } catch (error) {
      set({ profile: null, isLoading: false });
    }
  },

  clearUserProfile: () => {
    set({ profile: null });
    localStorage.removeItem('jwt');
    localStorage.removeItem('user');
  }
}));
