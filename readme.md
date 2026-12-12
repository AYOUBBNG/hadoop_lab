# Hadoop HDFS File Management

A Java-based application demonstrating fundamental file management operations using the **Apache Hadoop Distributed File System (HDFS) API**.

This project explores how Java applications interact with HDFS to create, read, inspect, and manage files in a distributed storage environment.

## Overview

The application demonstrates three core HDFS operations:

### 1. HDFSWrite – Write Files

Creates a file in HDFS and writes text content to it using the Hadoop `FileSystem` API.

### 2. ReadHDFS – Read Files

Opens an existing file stored in HDFS and reads its content line by line.

### 3. HadoopFileStatus – File Metadata and Management

Retrieves file metadata and HDFS storage information, including:

- File size
- File owner
- File permissions
- Replication factor
- Block size
- Block information and associated hosts

It also demonstrates file renaming within HDFS.

## Architecture

The application uses the Hadoop Java API to communicate with HDFS.

```text
        Java Application
               |
     +---------+---------+
     |         |         |
 HDFSWrite  ReadHDFS  HadoopFileStatus
     |         |         |
     +---------+---------+
               |
        Hadoop HDFS API
               |
      +--------+--------+
      |                 |
  FileSystem           Path
      |
  FileStatus
      |
  Hadoop Distributed
    File System (HDFS)
      |
  Distributed Storage
  Blocks & Replication
```

## Technologies

| Technology | Purpose |
|---|---|
| Java 8 | Application development |
| Apache Hadoop 3.2.0 | Distributed storage framework |
| HDFS Java API | File operations and metadata management |
| Maven | Dependency management and build automation |
| Hadoop MapReduce Client Core | Hadoop dependency used by the project |

**Note:** Although the project includes a Hadoop MapReduce dependency, its implemented functionality focuses on HDFS file management. It does not currently implement a MapReduce job.

## Key Concepts Demonstrated

- Distributed File Systems
- Hadoop HDFS Architecture
- Java Hadoop API
- File Creation and Reading
- File Metadata Inspection
- HDFS Blocks and Replication
- File Management Operations
- Maven Dependency Management

## Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK) 8
- Apache Hadoop 3.2.0
- Apache Maven
- A running Hadoop HDFS environment
- HDFS configuration files accessible to the application

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/ayoub-bounaga/hadoop_lab.git
cd hadoop_lab
```

### 2. Configure Hadoop

Make sure your Hadoop environment is configured correctly and that the application can access the required Hadoop configuration files, such as:

- `core-site.xml`
- `hdfs-site.xml`

Ensure that the HDFS services are running before executing the application.

### 3. Build the Project

```bash
mvn clean package
```

### 4. Run the Application

Execute the required Java class from your IDE or using the appropriate Maven/Java execution configuration.

The application provides separate examples for writing files, reading files, and inspecting HDFS file information.

> **Configuration note:** The exact execution commands and HDFS paths depend on the project's source code and Hadoop configuration.

## Learning Objectives

This project was developed as a practical introduction to Apache Hadoop and distributed storage. Its main objectives are to:

- Understand the fundamentals of HDFS.
- Interact with HDFS programmatically using Java.
- Perform basic file operations in a distributed environment.
- Explore file metadata, block storage, and replication.
- Understand how Hadoop's Java API communicates with HDFS.

## Project Scope

This repository focuses on **HDFS file management**, not large-scale data processing.

It serves as an academic laboratory project for understanding Hadoop's distributed storage capabilities and the integration of Java applications with HDFS.

## Author

**Ayoub Bounaga**

- GitHub: [@ayoub-bounaga](https://github.com/ayoub-bounaga)
- LinkedIn: [Ayoub Bounaga](https://www.linkedin.com/in/ayoub-bounaga/)

---

*Academic project – Apache Hadoop HDFS and Java integration.*
