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

WebUI.click(findTestObject('Page_GitHub/img_User avatar'))

WebUI.click(findTestObject('Page_GitHub/span_Gists'))

WebUI.click(findTestObject('Page_BambangPemenangs gists/strong_gist_d9452442cf723c8736f75e03be760671'))

WebUI.click(findTestObject('Page_coba/span_Edit'))

WebUI.setText(findTestObject('Page_Editing gist011949b528a9ee8ebf376539abebb7b4/input_Gist description'), 'coba edit gist')

WebUI.setText(findTestObject('Page_Editing gist011949b528a9ee8ebf376539abebb7b4/pre_Code coba'), 'code fix')

WebUI.click(findTestObject('Page_Editing gist011949b528a9ee8ebf376539abebb7b4/button_Update public gist'))

