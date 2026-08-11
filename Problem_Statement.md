# Problem Statement

## 1. Title

CampusHire – Smart Campus Internship & Placement Management Platform

## 2. Domain

HRTech / Education Technology

## 3. The Problem

### For students

Finding suitable internship, job, and off-campus opportunities is a fragmented and
unreliable process. Students must chase multiple sources — college notice boards, email
chains, messaging groups, individual company portals, and informal referrals — each with
different formats, deadlines, and eligibility rules. Important opportunities are easily
missed, and there is no single place to check what is available or to track an
application once it has been submitted.

### For recruiters

Companies and campus recruiters have the opposite problem. It is hard to publish a
position and keep track of the candidates who have applied, their status, and their
eligibility. Today this is often done with spreadsheets, email threads, and manual
follow-ups, which is error-prone and does not scale as the number of opportunities and
applications grows.

## 4. Why a centralized platform is useful

A single CampusHire platform gives students one place to discover opportunities and
track their applications, and gives recruiters one structured place to publish jobs and
see who has applied. A common system with clear data models (users, companies, jobs,
applications, resumes) removes the need to juggle disconnected channels and provides a
foundation that can grow into profile management, application tracking, and role-based
access later.

## 5. What CampusHire aims to solve (Review-I MVP scope)

The Review-I MVP demonstrates the end-to-end foundation of this idea:

1. **Secure user authentication** – students/recruiters register with a BCrypt-hashed
   password and log in to receive a JWT that protects API requests.
2. **Job management** – recruiters can create job postings, and any visitor can list them
   and view a single job by ID.

Later reviews extend this base with applications, resumes, company profiles, and
recruiter/administrator dashboards. Those features are deliberately **not** implemented
in Review-I.

## 6. Core Entities / Database Tables (planned model)

The overall planned database model contains at least five meaningful entities:

1. User
2. Company
3. Job
4. Application
5. Resume

Review-I implements the entities required by the two working modules: **User** and
**Job**. The other entities remain part of the planned model (see ER diagram) and are
added in later reviews.

## 7. Success Criteria for Review-I

- User registration works and passwords are stored as BCrypt hashes, never plaintext.
- Login returns a valid JWT.
- JWT-protected endpoints reject requests without a valid token and accept valid tokens.
- Recruiters can create a job; the job is persisted in MySQL.
- Anyone can list jobs and fetch a single job by ID.
- The full end-to-end flow works: client → REST API → service → repository → MySQL → response.

## 8. Out of Scope for Review-I

- Job applications, resume upload/parsing, notifications, recommendation/AI features.
- Recruiter/admin dashboards, analytics, payment, email services.
- Cloud or container deployment.
- Any feature from later reviews.