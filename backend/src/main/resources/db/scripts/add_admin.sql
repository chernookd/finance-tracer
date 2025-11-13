-- Insert admin:
-- username: mss_dominator; email: ur_email@gmail.com; password: coolAdmin2005
INSERT INTO users (username, email, password)
VALUES ('mss_dominator','ur_email@gmail.com', '$2a$10$k4tgpBtFno3IEVN6YkeMBePacGbs6vXixdEGiNO6O1FXrexoMtZ5e');

-- Assign admin role
INSERT INTO users_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u,
     roles r
WHERE u.username = 'mss_dominator'
  AND r.name IN ('ROLE_User', 'ROLE_Admin');