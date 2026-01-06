-- CREATING TABLE User
CREATE Table User(
    UserId int primary key auto_increment,
    userName varchar(30) NOT NULL,
    emailId varchar(50) NOT NULL,
    password varchar(20) NOT NULL,
    isPremiumUser boolean NOT NULL DEFAULT 0
);

-- CREATING TABLE Journalist

CREATE Table Journalist(
    JournalistId int primary key auto_increment,
    numberOfJournals int not null DEFAULT 0,
    UserId int not null,
    foreign key (UserId)references User(userId) ON DELETE CASCADE ON UPDATE CASCADE
);


-- CREATING TABLE Journals

CREATE Table Journals(
    journalId int primary key auto_increment,
    title varchar(50) NOT NULL,
    description varchar(250) NOT NULL,
    numberOfLikes int NOT NULL DEFAULT 0,
    numberOfComments int NOT NULL DEFAULT 0,
    isPremium boolean NOT NULL DEFAULT 0,
    JournalistId int not null,
    foreign key (JournalistId) references Journalist(JournalistId) ON DELETE CASCADE ON UPDATE CASCADE
);

-- CREATING TABLE LikedJournals
CREATE Table LikedJournals(
    likedId int primary key auto_increment,
    userId int not null,
    journalId int not null,
    foreign key (userId)references User(userId) ON DELETE CASCADE ON UPDATE CASCADE,
    foreign key (journalId)references Journals(journalId) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE Table SavedJournals(
    savedId int primary key auto_increment,
    userId int not null,
    journalId int not null,
    foreign key (userId)references User(userId) ON DELETE CASCADE ON UPDATE CASCADE,
    foreign key (journalId)references Journals(journalId) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE Table CommentedJournals(
    commentId int primary key auto_increment,
    userId int not null,
    journalId int not null,
    Comments varchar(100) NOT NULL,
    foreign key (userId)references User(userId) ON DELETE CASCADE ON UPDATE CASCADE,
    foreign key (journalId)references Journals(journalId) ON DELETE CASCADE ON UPDATE CASCADE
);