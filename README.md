sample test step:

Run DemoApplication.java as Java application
database: http://localhost:8080/h2-console/login.do?jsessionid=0287b62ab7b8d48dc68e405f0802766d

Login info:

Saved Settings:	
Generic H2 (Embedded)

Setting Name:	
Generic H2 (Embedded)

Driver Class:	org.h2.Driver
JDBC URL:	jdbc:h2:mem:testdb
username:sa
password (keep as empty):



Task 1 : 1Price aggregation 

output refer to the table 
TRADING_PAIR


Task 2: Create an api to retrieve the latest best aggregated price.
>curl -X GET http://localhost:8080/api/price
[{"priceId":null,"symbol":"ETHUSDT","bidPrice":3035.32,"bidQuantity":5.3006,"bidSource":"BINANCE","askPrice":3034.52,"askQuantity":0.2414,"askSource":"HUOBI","priceDate":"2025-12-01T00:13:44.2818039"},{"priceId":null,"symbol":"BTCUSDT","bidPrice":91493.02,"bidQuantity":0.98957,"bidSource":"BINANCE","askPrice":91490.12,"askQuantity":0.581552,"askSource":"HUOBI","priceDate":"2025-12-01T00:13:44.2818039"},{"priceId":null,"symbol":"BTCETH","bidPrice":30.149779866338005,"bidQuantity":0.001115,"bidSource":"HUOBI","askPrice":30.142795487790412,"askQuantity":0.1846902355906237,"askSource":"BINANCE","priceDate":"2025-12-01T00:13:44.2818039"},{"priceId":null,"symbol":"ETHBTC","bidPrice":0.03317542330820173,"bidQuantity":0.98957,"bidSource":"BINANCE","askPrice":0.03316773802108228,"askQuantity":0.2414,"askSource":"HUOBI","priceDate":"2025-12-01T00:13:44.2818039"}]

Task 3. Create an api which allows users to trade based on the latest best aggregated
price.
>curl -X POST http://localhost:8080/api/trade ^
     -H "Content-Type: application/json" ^
     -d "{\"fromCurrency\": \"USDT\", \"toCurrency\": \"BTC\", \"fromAmountToTrade\": 5000, \"tradeType\": \"BUY\"}"


Trade executed successfully



Task 4. Create an api to retrieve the user’s crypto currencies wallet balance

use cmd:
>>    curl -X GET http://localhost:8080/api/wallet

output

[{"balance":40000.0,"cryptocurrency":"USDT","id":"userOne"},{"balance":0.1092997456,"cryptocurrency":"BTC","id":"userOne"}]


Task 5
Create an api to retrieve the user trading history
>>  curl -X GET http://localhost:8080/api/trading-history



{"trades":[{"REQUESTED_TRADE_DATE_TIME":"2025-12-01T00:12:16.115061","TRADE_REQUEST_ID":"e2294273-af2c-4cab-8b36-c0f990e86030","FROM_AMOUNT":5000.0,"USER_ID":"userOne","ACTUAL_TRADE_DATE_TIME":"2025-12-01T00:12:16.275087","TRADE_DETAILS":[{"tradeId":"802f5753-45df-4d99-b32d-1b444b714aec","actualTradeDateTime":"2025-12-01T00:12:16.264863","fromAmount":5000.0,"totalValue":0.05466089637092097}],"FROM_CURRENCY":"USDT","TRADE_TYPE":"BUY","TO_CURRENCY":"BTC"},{"REQUESTED_TRADE_DATE_TIME":"2025-12-01T00:15:06.23538","TRADE_REQUEST_ID":"38e7410d-8827-4561-8c7c-6bafa7d4c1b2","FROM_AMOUNT":5000.0,"USER_ID":"userOne","ACTUAL_TRADE_DATE_TIME":"2025-12-01T00:15:06.353046","TRADE_DETAILS":[{"tradeId":"94282396-be44-4bb7-9094-c2ac723d0229","actualTradeDateTime":"2025-12-01T00:15:06.352905","fromAmount":5000.0,"totalValue":0.05463884922715533}],"FROM_CURRENCY":"USDT","TRADE_TYPE":"BUY","TO_CURRENCY":"BTC"}]}



