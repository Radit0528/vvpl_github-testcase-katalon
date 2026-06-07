import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://github.com/')

WebUI.click(findTestObject('Page_GitHub  Change is constant. GitHub kee_cf213a/a_Sign in'))

WebUI.setText(findTestObject('Page_Sign in to GitHub  GitHub/input_Username or email address'), 'BambangPemenang')

WebUI.click(findTestObject('Page_Sign in to GitHub  GitHub/input_Password'))

WebUI.setEncryptedText(findTestObject('Page_Sign in to GitHub  GitHub/input_Password'), 'BbwJzrd19yOFmoygjY/f7A==')

WebUI.click(findTestObject('Page_Sign in to GitHub  GitHub/input_commit'))

WebUI.click(findTestObject('Page_GitHub/span_Type _ to search'))

WebUI.setText(findTestObject('Page_GitHub/input_Search'), 'Radit0528')

WebUI.click(findTestObject('Page_GitHub/span_Radit0528'))

WebUI.click(findTestObject('Page_Repository search results/a__R_psraqdb'))

WebUI.click(findTestObject('Page_User search results/span_Wisnu Rananta Raditya Putra'))

WebUI.click(findTestObject('Page_Radit0528 (Wisnu Rananta Raditya Putra)/input_commit'))

WebUI.click(findTestObject('Page_Radit0528 (Wisnu Rananta Raditya Putra)/input_commit_1'))

