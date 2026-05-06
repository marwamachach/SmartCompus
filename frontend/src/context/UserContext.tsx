import React, { createContext, useContext, useState } from 'react'

interface UserContextType {
  userId: number | null
  setUserId: (id: number | null) => void
}

const UserContext = createContext<UserContextType>({
  userId: null,
  setUserId: () => {},
})

export const UserProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [userId, setUserId] = useState<number | null>(null)
  return (
    <UserContext.Provider value={{ userId, setUserId }}>
      {children}
    </UserContext.Provider>
  )
}

export const useUser = () => useContext(UserContext)
