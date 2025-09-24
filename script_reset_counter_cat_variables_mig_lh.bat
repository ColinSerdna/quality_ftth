:: By Ing Colin

@echo off
setlocal

:: Creation of variables:
set H_OST=127.0.0.1
set U_SER=****
set P_ASSWORD=*********
set D_ATABASE=calidad_ftth

set LOCAL_PATH=C:\Users\dell\Documents\RCA\Queries\rnum\practice\Office\reset variables\
set FILENAME=script_reset_counter_cat_variables_mig_lh.sql
	
mysql -h%H_OST% -u%U_SER% -p%P_ASSWORD% %D_ATABASE% < "%LOCAL_PATH%"%FILENAME%

::pause
exit

