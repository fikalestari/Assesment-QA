import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

// POST Request
def postResponse = WS.sendRequest(findTestObject('CreatePost'))

WS.verifyResponseStatusCode(postResponse, 201)

// GET Request
def getResponse = WS.sendRequest(findTestObject('GetPosts'))

WS.verifyResponseStatusCode(getResponse, 200)

println(getResponse.getResponseText())