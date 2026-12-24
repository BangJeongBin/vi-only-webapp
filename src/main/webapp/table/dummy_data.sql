-- board_users 더미 데이터
INSERT INTO board_users (user_id, user_pw, user_name, user_email, user_role) 
    VALUES ('admin', 'admin123', '관리자', 'admin@test.com', 'ADMIN');

INSERT INTO board_users (user_id, user_pw, user_name, user_email) 
    VALUES ('user01', 'user01', '홍길동', 'user01@test.com');

INSERT INTO board_users (user_id, user_pw, user_name, user_email) 
    VALUES ('user02', 'user02', '세종대왕', 'user02@test.com');

INSERT INTO board_users (user_id, user_pw, user_name, user_email) 
    VALUES ('user03', 'user03', '유관순', 'user03@test.com');

INSERT INTO board_users (user_id, user_pw, user_name, user_email) 
    VALUES ('user04', 'user04', '이순신', 'user04@test.com');


-- board_posts 더미 데이터
INSERT INTO board_posts (user_id, post_title, post_content, post_pw) 
    VALUES (
	'admin',
    	'공지사항',
    	'안녕하세요. 공지사항 입니다. 잘부탁드립니다~~',
    	'admin'
);

INSERT INTO board_posts (user_id, post_title, post_content, post_pw) 
    VALUES (
    	'user01',
	'게시물01',
	'게시물01',
	'user01'
);

INSERT INTO board_posts (user_id, post_title, post_content, post_pw) 
    VALUES (
    	'user02',
	'게시물02',
	'게시물02',
	'user02'
);

INSERT INTO board_posts (user_id, post_title, post_content, post_pw) 
    VALUES (
    	'user03',
	'게시물03',
	'게시물03',
	'user03'
);

INSERT INTO board_posts (user_id, post_title, post_content, post_pw) 
    VALUES (
    	'user04',
	'게시물04',
	'게시물04',
	'user04'
);


-- board_attachments 더미 데이터

INSERT INTO board_attachments (post_num, og_attach_name, attach_size)
    VALUES (
    	2,
	'게시물01.txt',
	1024
);

-- 2026.12.24 DB commit 완료
