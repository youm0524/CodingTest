-- 코드를 입력하세요
with a as (
    SELECT OS.user_id, os.product_id, os.sales_date
from USER_INFO UI, ONLINE_SALE OS
where year(UI.joined) = 2021
and UI.user_id = OS.user_id
)

select YEAR(sales_date) AS YEAR,
       MONTH(sales_date) AS MONTH,
       count(distinct user_id) as PURCHASED_USERS, 
       round(
           count(distinct user_id)/
             (SELECT COUNT(*)
            FROM USER_INFO
            WHERE YEAR(JOINED) = 2021), 1
       ) as PUCHASED_RATIO
from a
group by year(sales_date), month(sales_date)
ORDER BY YEAR, MONTH;