EXEC xp_instance_regwrite N'HKEY_LOCAL_MACHINE',
    N'Software\Microsoft\MSSQLServer\AP-AAD-PC1VKETK',
    N'LoginMode', REG_DWORD, 2;