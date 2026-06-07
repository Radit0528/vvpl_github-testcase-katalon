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

WebUI.click(findTestObject('Page_GitHub/a_BambangPemenang_baris ke 1'))

WebUI.click(findTestObject('Page_BambangPemenangppp/a_tes.html, (File)'))

WebUI.click(findTestObject('Page_ppptes.html at main  BambangPemenangppp/a__r_30'))

WebUI.click(findTestObject('Page_Editing ppptes.html at main  BambangPe_40b0c1/div_cm-line'))

WebUI.setText(findTestObject('Page_Editing ppptes.html at main  BambangPe_40b0c1/div_codemirror-label focus-trap-help-panel'), 
    '<!DOCTYPE html>\n<html>\n<head>\n<title>pppp</title>\n</head>\n\n\n<body>\npppp\n</body>\n\n\n</html>\n\n\ntes\n\n\n12345')

WebUI.click(findTestObject('Page_Editing ppptes.html at main  BambangPe_40b0c1/a_Cancel changes'))

