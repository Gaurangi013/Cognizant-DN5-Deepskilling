# Git HOL 1  -- Initialize Git Repository

### What is Git?

Git is a Distributed Version Control System (DVCS) used to track changes in source code.

### What is a Repository?

A repository is a storage area where Git tracks all project files and history.

There are two types:

- Local Repository
- Remote Repository (GitHub)


## Git Workflow

```
Working Directory
        │
    git add
        ▼
   Staging Area
        │
     git commit
        ▼
  Local Repository
        │
    git push
        ▼
  GitHub Repository
```

## Commands
### Initialize Git

```
git init
```

Creates a new Git repository.

### Check Status

```
git status
```

Shows

- Untracked files
- Modified files
- Staged files

### Add File

```
git add welcome.txt
```

Add one file.

OR

```
git add .
```

Add all files.

### Commit

```
git commit -m "Initial Commit"
```

Saves changes permanently.

### View Commit History

```
git log
```

Short version

```
git log --oneline
```

# Git HOL 2   ---  .gitignore (Ignore unnecessary files.)

## What is .gitignore?

It tells Git which files should NOT be tracked.

Example

```
*.log
log/
*.class
target/
node_modules/
```

## Why use .gitignore?

Avoid uploading

- Log files
- Build files
- Temporary files
- IDE settings

## Commands

Create

```
touch .gitignore
```

Windows

```
echo *.log > .gitignore
```

Check ignored files

```
git status
```

Ignored files will not appear.


## Commit

```
git add .gitignore

	git commit -m "Added .gitignore"

git push origin branch-name
```


# Git HOL 3   --- Branching (Create, switch, merge and delete branches.)

## Why Branch?

Allows multiple developers to work independently.
Main branch remains safe.

## Important Terms

Main Branch

Production code

Feature Branch

New feature development


## Commands

### List Branches

```
git branch
```

### Create Branch

```
git branch GitNewBranch
```

OR

```
git checkout -b GitNewBranch
```


### Switch Branch

```
git checkout GitNewBranch
```

or

```
git switch GitNewBranch
```


### Add Changes

```
git add .
```


### Commit

```
git commit -m "Added branch file"
```


### Merge

Go to Main Branch

```
git switch week6-microservices
```

Merge

```
git merge GitNewBranch
```


### Delete Branch

```
git branch -d GitNewBranch
```


### Push

```
git push origin week6-microservices
```


## Branch Workflow

```
Main
 │
 ├───────────────► Feature Branch
 │                     │
 │                Development
 │                     │
 └◄────Merge───────────┘
```


# Git HOL 4 ----- Merge Conflict

## What is Merge Conflict?

A merge conflict occurs when two branches modify the same file and same lines differently.
Git cannot decide automatically.
Developer must resolve it manually.


## Conflict Example

```
<<<<<<< HEAD
Hello Main Branch
=======
Hello GitWork Branch
>>>>>>> GitWork
```


## Resolution

Keep required content.

Example

```
<message>Hello from Main Branch</message>
<message>Hello from GitWork Branch</message>
```


## Commands

Create Branch

```
git checkout -b GitWork
```

Commit

```
git add .

git commit -m "Added hello.xml"
```

Switch

```
git switch week6-microservices
```

Merge

```
git merge GitWork
```

Conflict occurs.

Resolve manually.

Stage

```
git add hello.xml
```

Commit

```
git commit -m "Resolved merge conflict"
```

Delete Branch

```
git branch -d GitWork
```

Push

```
git push origin week6-microservices
```

# Git HOL 5 ----Repository Cleanup & Verification

## Important Points

Verify repository is clean
Check available branches
Pull latest changes
Push pending commits (if any)
Verify GitHub is updated


## Commands

Repository Status

```
git status
```

Expected

```
nothing to commit
working tree clean
```


List Branches

```
git branch
```


Pull Latest Changes

```
git pull origin week6-microservices
```

Expected

```
Already up to date
```


Push Changes

```
git push origin week6-microservices
```

Expected

```
Everything up-to-date
```




# Most Important Git Commands

```
git init
git clone URL
git status
git add .
git add filename
git commit -m "message"
git log
git log --oneline
git branch
git checkout branch-name
git checkout -b branch-name
git switch branch-name
git merge branch-name
git branch -d branch-name
git pull origin branch-name
git push origin branch-name
git fetch
git diff
git restore filename
git rm --cached filename
git remote -v
```