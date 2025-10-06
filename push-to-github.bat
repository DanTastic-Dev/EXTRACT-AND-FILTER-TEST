@echo off
REM GitHub Push Script
REM Replace YOUR_GITHUB_USERNAME with your actual GitHub username
REM Replace YOUR_REPO_NAME with your repository name

echo ========================================
echo    PUSH TO GITHUB
echo ========================================
echo.

REM Set your repository URL here
set REPO_URL=https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPO_NAME.git

echo Current repository status:
git status
echo.

echo Adding remote repository...
git remote add origin %REPO_URL%
echo.

echo Pushing to GitHub...
git push -u origin master
echo.

echo ========================================
echo    PUSH COMPLETE!
echo ========================================
echo.
echo Your repository is now on GitHub at:
echo %REPO_URL%
echo.

pause
