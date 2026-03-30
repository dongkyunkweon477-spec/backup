create table movie_test(
    m_no number(3) primary key ,
    m_title varchar2(30 char) not null ,
    m_actor varchar2(30 char) not null ,
    m_img varchar2(200 char) not null ,
    m_story varchar2(500 char) not null
);

create sequence movie_test_seq;


insert into movie_test values (movie_test_seq.nextval,'매트릭스','키아누','a.jpg','가상세계이야기~~^^');
insert into movie_test values (movie_test_seq.nextval,'악마를 보았다','최민식','a.jpg','사랑 이야기~~^^');
insert into movie_test values (movie_test_seq.nextval,'인터스텔라','매튜 맥커너히','b.jpg','우주를 넘나드는 감동 이야기');
insert into movie_test values (movie_test_seq.nextval,'기생충','송강호','c.jpg','계급 사회를 풍자한 이야기');
insert into movie_test values (movie_test_seq.nextval,'아이언맨','로버트 다우니 주니어','d.jpg','천재 공학자의 히어로 이야기');
insert into movie_test values (movie_test_seq.nextval,'어벤져스','크리스 에반스','e.jpg','히어로들이 힘을 합치는 이야기');
insert into movie_test values (movie_test_seq.nextval,'타이타닉','레오나르도 디카프리오','f.jpg','비극적인 사랑 이야기');
insert into movie_test values (movie_test_seq.nextval,'조커','호아킨 피닉스','g.jpg','광기의 탄생 이야기');
insert into movie_test values (movie_test_seq.nextval,'스파이더맨','톰 홀랜드','h.jpg','청년 히어로 성장 이야기');
insert into movie_test values (movie_test_seq.nextval,'겨울왕국','이디나 멘젤','i.jpg','자매의 사랑과 모험 이야기');

select *from movie_test;