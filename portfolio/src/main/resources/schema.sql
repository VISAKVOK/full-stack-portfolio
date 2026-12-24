
alter table "form-request" drop column email_addresses


alter table "jouney-card" drop column date;

alter table "feature-project" add column  icon_name varchar(255);
alter table "jouney-card" add column  date date;

DELETE FROM social_links WHERE social_id = 1;