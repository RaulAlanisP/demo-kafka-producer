# demo-kafka-producer

curl --location 'http://localhost:8080/send' \
--header 'Content-Type: application/json' \
--data '{
  "ChangeStatusRequestEBM": {
    "context": {
      "orderId": "63150",
      "activityId": "149837",
      "status": "O",
      "statusDate": "",
      "sourceChannel": "Matrixx",
      "apiName": "",
      "systemId": "ESB",
      "reasonCode": "ACT_T5G",
      "attuid": "",
      "prerequisite_order_id": ""
    },
    "configuration": {
      "currentMSISDN": "2229206748",
      "currentIMEI": "",
      "currentIMSI": "334050011731769",
      "crmOrderId": "ACT_T5GP-1761862146074",
      "baseOfferId": "283555485",
      "brandInd": "ATT",
      "subscriptionType": "Prepaid",
      "deviceId": "",
      "iccId": "89520000002502745224",
      "featureBits": "1",
      "newFeatureBits": "3"
    }
  }
}'
