-- Create database
CREATE DATABASE IF NOT EXISTS droidbuilderDB;
USE droidbuilderDB;

-- Drop tables if they exist
DROP TABLE IF EXISTS partRightLegs;
DROP TABLE IF EXISTS partLeftLegs;
DROP TABLE IF EXISTS partRightArms;
DROP TABLE IF EXISTS partLeftArms;
DROP TABLE IF EXISTS partTorsos;
DROP TABLE IF EXISTS partHeads;
DROP TABLE IF EXISTS droidRegistry;

-- Create droidRegistry table
CREATE TABLE droidRegistry (
    DroidID VARCHAR(50) PRIMARY KEY,
    DroidType ENUM('Battle', 'Protocol', 'Security') NOT NULL,
    CONSTRAINT chk_droidtype CHECK (DroidType IN ('Battle', 'Protocol', 'Security'))
);

-- Create partHeads table
CREATE TABLE partHeads (
    DroidID VARCHAR(50) NOT NULL,
    HeadID VARCHAR(100) NOT NULL,
    HeadLength DECIMAL(10,2) NOT NULL,
    HeadWidth DECIMAL(10,2) NOT NULL,
    HeadWeight DECIMAL(10,2) NOT NULL,
    HeadCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, HeadID),
    CONSTRAINT fk_heads_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);

-- Create partTorsos table
CREATE TABLE partTorsos (
    DroidID VARCHAR(50) NOT NULL,
    TorsoID VARCHAR(100) NOT NULL,
    TorsoLength DECIMAL(10,2) NOT NULL,
    TorsoWidth DECIMAL(10,2) NOT NULL,
    TorsoWeight DECIMAL(10,2) NOT NULL,
    TorsoCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, TorsoID),
    CONSTRAINT fk_torsos_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);

-- Create partLeftArms table
CREATE TABLE partLeftArms (
    DroidID VARCHAR(50) NOT NULL,
    LArmID VARCHAR(100) NOT NULL,
    LArmLength DECIMAL(10,2) NOT NULL,
    LArmWidth DECIMAL(10,2) NOT NULL,
    LArmWeight DECIMAL(10,2) NOT NULL,
    LArmCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, LArmID),
    CONSTRAINT fk_leftarms_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);

-- Create partRightArms table
CREATE TABLE partRightArms (
    DroidID VARCHAR(50) NOT NULL,
    RArmID VARCHAR(100) NOT NULL,
    RArmLength DECIMAL(10,2) NOT NULL,
    RArmWidth DECIMAL(10,2) NOT NULL,
    RArmWeight DECIMAL(10,2) NOT NULL,
    RArmCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, RArmID),
    CONSTRAINT fk_rightarms_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);

-- Create partLeftLegs table
CREATE TABLE partLeftLegs (
    DroidID VARCHAR(50) NOT NULL,
    LLegID VARCHAR(100) NOT NULL,
    LLegLength DECIMAL(10,2) NOT NULL,
    LLegWidth DECIMAL(10,2) NOT NULL,
    LLegWeight DECIMAL(10,2) NOT NULL,
    LLegCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, LLegID),
    CONSTRAINT fk_leftlegs_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);

-- Create partRightLegs table
CREATE TABLE partRightLegs (
    DroidID VARCHAR(50) NOT NULL,
    RLegID VARCHAR(100) NOT NULL,
    RLegLength DECIMAL(10,2) NOT NULL,
    RLegWidth DECIMAL(10,2) NOT NULL,
    RLegWeight DECIMAL(10,2) NOT NULL,
    RLegCost DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (DroidID, RLegID),
    CONSTRAINT fk_rightlegs_droid FOREIGN KEY (DroidID) 
        REFERENCES droidRegistry(DroidID) 
        ON DELETE CASCADE
);
