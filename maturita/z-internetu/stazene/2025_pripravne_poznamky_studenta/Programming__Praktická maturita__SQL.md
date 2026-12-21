# Create
---
```
use MaturitaTest
go

create table dbo.UserRole
(
	ID int identity(1,1) primary key,
	roleName varchar(25) unique not null
)

create table dbo.Users
(
	ID int identity(1,1) primary key,
	userName varchar(50) unique not null,
	dateCreated Datetime default getdate(),
	userRole int not null,
	active bit not null default 1,

	foreign key (userRole) references dbo.UserRole(ID)
);
```
---
# Insert
---
```
insert into dbo.UserRole (roleName)
values
('Admin'),
('Default')

insert into dbo.Users(userName,userRole,active)
values
('Ludek',1,0),
('Adam',2,1)
```
---
# Select
- Speciání atributy
	- DISTINCT - Neopakující se záznamy
	- BETWEEN - hodnota je mezi
		- WHERE Price BETWEEN 10 AND 20;
	- LIKE - Hledá v textu
		- \% -  Reprezentuje několik znaků
		- _ - Reprezentuje jeden znak
	- COUNT, SUM, AVG, MAX, MIN

---
```
select *
from dbo.UserRole

select u.userName, r.roleName
from users u join dbo.UserRole r on u.userRole = r.ID
where r.roleName like 'Admin'

select r.roleName, count(*) as 'Pocet uzivatelu ve skupine'
from users u join dbo.UserRole r on u.userRole = r.ID
where u.active = 1
group by r.roleName
order by  'Pocet uzivatelu ve skupine' DESC
```
---
## Select Into
- Překopíruje data z jedne do druhe tabulky
---
```
select * into dbo.UsersBackup
from dbo.Users
```
---
# Update
---
```
update dbo.Users
set userName = 'Ludek1'
where id = 1
```
---
# Alter
---
```
alter table dbo.UserRole
add DateCreated datetime
```
---

# Check
---
```
CREATE TABLE Product (
    ID int identity(1,1) primary key,
	productName varchar(50) not null,
	price int not null,

    CHECK (price > 0)
); 
```
---
# Drop
---
```
drop table dbo.UsersBackup;
```
---
# Funkce se dny
## DATEADD
- Přidá datum
- Interval
	- DAY - dd
	- WEEK - ww
	- MONTH - mm
	- YEAR - yyyy
---
```
select DATEADD(m,10,dateCreated)
from dbo.Users
```
---
## DATEDIFF
---
```
SELECT dateCreated
FROM dbo.Users
WHERE DATEDIFF(dd,dateCreated,GETDATE())< 10
```
---