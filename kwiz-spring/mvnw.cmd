@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM
@REM   Copyright (c) 2006-2012 Franz Bauer, Christoph Clemen, Christian Stein
@REM   All rights reserved.
@REM
@REM   Redistribution and use in source and binary forms, with or without
@REM   modification, are permitted provided that the following conditions
@REM   are met:
@REM   1. Redistributions of source code must retain the above copyright
@REM      notice, this list of conditions and the following disclaimer.
@REM   2. Redistributions in binary form must reproduce the above copyright
@REM      notice, this list of conditions and the following disclaimer in the
@REM      documentation and/or other materials provided with the distribution.
@REM   3. Neither the name of paxtools, q2aml, or the names of its
@REM      contributors may be used to endorse or promote products derived from
@REM      this software without specific prior written permission.
@REM
@REM THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
@REM AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
@REM IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
@REM ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
@REM LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
@REM CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
@REM SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
@REM INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
@REM CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
@REM ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
@REM POSSIBILITY OF SUCH DAMAGE.
@REM

@REM
@REM   This batch file will download maven and run your goals.
@REM   In order for this script to work in a Windows environment, you'll need to have
@REM   internet connectivity.
@REM

@setlocal
@echo off

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.

set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%..

@REM Resolve any "." and ".." in APP_HOME to make it shorter.
for %%i in ("%APP_HOME%") do set APP_HOME=%%~fi

setlocal enabledelayedexpansion
set "MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6\5b4d61bedb2a3a9ca24c49d8c4df6d34"

if not exist "!MAVEN_HOME!\bin\mvn.cmd" (
    echo ERROR: Maven not found at !MAVEN_HOME!
    echo Please ensure Maven is installed at this location.
    exit /b 1
)

set "MAVEN_CMD=!MAVEN_HOME!\bin\mvn.cmd"

@REM
@REM Find java.exe
@REM

if defined JAVA_HOME goto findJavaFromJavaHome

set JAVA_EXE=java.exe
%JAVA_EXE% -version >nul 2>&1
if "%ERRORLEVEL%" == "0" goto init

echo.
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto error

:findJavaFromJavaHome
set JAVA_HOME=%JAVA_HOME:"=%
set JAVA_EXE=%JAVA_HOME%\bin\java.exe

if exist "%JAVA_EXE%" goto init

echo.
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto error

@REM Initialize environment
:init

@REM Find the project basedir, i.e. the directory that contains the folder ".mvn".
@REM
@REM Fallback strategy: using the current directory if the .mvn folder does not exist
@REM and hope the current directory is correct.
@REM But only if not called from cmd.exe context (see issue #16845)
@REM
if not "%MAVEN_SKIP_RC%" == "" goto skipRcPre
@REM check for pre script, once with legacy .bat ending and once with .cmd ending
if exist "%USERPROFILE%\mavenrc_pre.bat" (
    "%USERPROFILE%\mavenrc_pre.bat" "%0" %*
)
if exist "%USERPROFILE%\mavenrc_pre.cmd" (
    "%USERPROFILE%\mavenrc_pre.cmd" "%0" %*
)
:skipRcPre

@setlocal

set MAVEN_CMD_LINE_ARGS=%*

@REM Start Maven
:runm2Batch
"!MAVEN_CMD!" %MAVEN_CMD_LINE_ARGS%

if %ERRORLEVEL% neq 0 (
    goto error
)
goto end

:error
set ERROR_CODE=%ERRORLEVEL%

:end
@endlocal & set ERROR_CODE=%ERROR_CODE%

if not "%MAVEN_SKIP_RC%"=="" goto skipRcPost
@REM check for post script, once with legacy .bat ending and once with .cmd ending
if exist "%USERPROFILE%\mavenrc_post.bat" (
    "%USERPROFILE%\mavenrc_post.cmd" "%0" %*
)
if exist "%USERPROFILE%\mavenrc_post.cmd" (
    "%USERPROFILE%\mavenrc_post.cmd" "%0" %*
)
:skipRcPost

@endlocal & exit /b %ERROR_CODE%
