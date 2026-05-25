**Software Engineering Testing** (CMPE3008/5000)
Semester 1, 2026

# Software Design Assignment 1

**Due:** Monday 18 May, 23:59 AWST, or as advised by the unit coordinator.
**Weight:** 30% (CMPE3008) or 35% (CMPE5000)
**Marks Available:** TBA

```
Contents
```

This is a group assignment; you must be a member of a group of 2–4 students. Ensure you
complete the Assignment Group Request Form ASAP.

Your task (in your group) is to devise a set of **functional** and **non-functional** tests of a web-
based application. This will involve some investigation. All together, as a group, you will need
to produce:

**1.** Test code;
**2.** A written report;
**3.** A video presentation.

All group members are expected to participate equitably in all three of these components.

## 1  The System Under Test

You can choose any web-based system to act as your “system under test”. It’s recommended
that you choose a relatively simple one; e.g.:

```
1 The System Under Test
2 Your Tools
3 Testing (10 marks)
4 Report (10 marks)
5 Video Presentation (10 marks)
6 Submission
7 Group and Individual Marks
8 Academic Integrity
```

You may be able to use an already-running online service, OR (particularly for open-source
apps) you can launch a private copy of the server on your own machine.

If you like, you can use generative AI to create the system to be tested, AND/OR to help you
get the system running. If you do so, you must provide a complete record of the prompts you
used.

(These are the _only_ permitted uses of generative AI in this assignment, and any other use will
risk academic misconduct charges.)

## 2  Your Tools

It shouldn’t be necessary to understand (or even necessarily see) the production code. Rather,
you must use Selenium IDE to help perform “record-and-playback” testing, based on being
able to access a running copy of the system.

Selenium IDE can be installed as a Firefox (not Chrome) browser extension, or as a standalone
application. (Despite the term “IDE”, it’s not really a traditional IDE, just a testing-specific tool.)

Selenium IDE is able to generate and export Java or Python-based test code.

It’s recommended you spend some time investigating and experimenting with Selenium!

## 3  Testing (10 marks)

Use Selenium to create a series of tests for your chosen system. These will be high-level tests,
specifically:

```
◼ An image gallery viewer;
◼ A message forum;
◼ A podcast/music player;
◼ An RSS reader.
```

```
◼ Functional tests, verifying the ability of the system to perform certain user-level tasks;
Non-Functional (or Cross-Functional ) tests, verifying aspects of the system’s
performance, such as response time (time taken to perform a given task), throughput
(number of things it can do per unit of time ), permissible data sizes (how much data it can
handle), and related metrics.
```

### ◼

These tests will need to be implemented in code (either Java or Python). However, be aware
that they are _not_ unit or integration tests.

Since you won’t (probably) have access to the specification, you can decide upon an arbitrary
“expected result” from each of the tests.

Your group will be expected to create (at least) 2 ×𝑁 tests, where 𝑁 is the size of your group (2,
3 or 4). That is, groups of 2 should create 4 tests overall, groups of 3 should create 6 tests, and
groups of 4 should create 8 tests.

At least 2 of your tests overall must be non-functional **[4 marks]** , and at least 2 must be
functional **[6 marks]**.

```
Failing tests
```

```
It is NOT crucial that you actually get your tests working, provided that:
```

## 4  Report (10 marks)

Your report should address the following key areas:

```
(You don’t specifically need to test all these metrics; they are just to illustrate the choices
you can make.)
```

```
◼ You demonstrate a reasonable attempt to implement them; and
If they don’t work (or don’t work reliably), your report should explore likely reasons
for the test failure(s).
```

### ◼

```
[2 marks] —What your chosen production code system is, particularly the specific
functionality and non-functional characteristics you’re testing.
```

### ◼

```
[5 marks] —Your approach to functional and non-functional testing; that is, what you did
in order to create tests for the application.
```

### ◼

```
[3 marks] —A brief prediction of what kinds of future changes to the application could
cause your tests to fail.
```

```
Note
```

### ◼

You must also:
Credit each group member for the specific parts of the assignment they contributed to.
Use appropriate in-text citations for all sources used, and include a bibliography.

## 5  Video Presentation (10 marks)

You must prepare a video presentation that:

The video should:

Your video does not need high production values, as long as it’s clear.

```
Ideas for video recording
```

## 6  Submission

Share a link to your video recording, and combine all _other_ files together as one .zip file. _Each_
group member should upload the .zip file to the “Assignments” area on Blackboard prior to
the deadline.

```
If you can’t get your tests to reliably work as it is, provide careful reasoning about why
this might be.
```

```
◼ Credit each group member for the specific parts of the assignment they contributed to.
◼ Use appropriate in-text citations for all sources used, and include a bibliography.
```

```
◼ [4 marks] —Shows the tests working (or failing!);
◼ [3 marks] —Discusses how you planned and researched the task;
◼ [3 marks] —Discusses what you learnt from it.
```

```
◼ Be clear and understandable.
◼ Be presented by all group members, each one discussing some part of it.
Be approximately 𝑁× 5 minutes in length, where 𝑁 is the size of your group—10 minutes
for groups of 2, 15 minutes for groups of 3, and 20 minutes for groups of 4.
```

### ◼

```
◼ Record a Microsoft Teams meeting, or similar.
◼ Get the group together, and record on a phone camera.
Have each group member record their own part separately, then stitch the separate
videos together.
```

### ◼

Include all Selenium-specific files, as well as Java or Python test code.

**Verify your submission**. After submitting, re-download your submission and check it! (You
bear personal responsibility for the completeness and correctness of your submission.)

```
Extensions
```

```
If one or more group members are given extensions, the deadline for the whole group
will be extended by the amount of the longest individual extension.
```

## 7  Group and Individual Marks

The marker will produce a group mark based on applying each of the abovementioned criteria
to the whole submission.

Individual group members will receive a mark adjustment (up or down) to reflect their
personal contribution relative to the group’s overall effort. This will be judged by the quantity
and quality of the work credited to each group member.

If there is reasonable evidence that a student has made _no contribution at all_ , they will
personally receive a mark of 0 for the assignment (without impacting the marks for other
group members).

### CMPE

```
For CMPE5000 students, where the assessment is worth 35%, it will still be marked out of
30, but each assignment mark will be worth^3350 =1.167 unit marks. For instance, an
assignment mark of 20 (out of 30) will equate to 23.333 unit marks (out of 35).
```
