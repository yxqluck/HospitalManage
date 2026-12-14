-- 初始化登录账号（密码均为 123456，BCrypt 哈希）
-- 重复执行不会重复插入，只会把密码/角色恢复成初始值
INSERT INTO hospital_user (username, password, nickname, role, doctor_id, status, deleted)
VALUES
    ('admin',  '$2a$10$jwdr49sSKb199SiCYclYJ.XpTbH6o5uFCZQiDVRoQtFjG7OkDnR4u', '系统管理员', 'ADMIN',  NULL, 0, 0),
    ('doctor', '$2a$10$jwdr49sSKb199SiCYclYJ.XpTbH6o5uFCZQiDVRoQtFjG7OkDnR4u', '张医生',    'DOCTOR', NULL, 0, 0),
    ('nurse',  '$2a$10$jwdr49sSKb199SiCYclYJ.XpTbH6o5uFCZQiDVRoQtFjG7OkDnR4u', '李护士',    'NURSE',  NULL, 0, 0)
ON DUPLICATE KEY UPDATE
    password = VALUES(password),
    nickname = VALUES(nickname),
    role     = VALUES(role),
    status   = 0,
    deleted  = 0;
