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

WebUI.setText(findTestObject('Page_Sign in to GitHub  GitHub/input_Username or email address'), 'wisnuranantaradityaputra')

WebUI.click(findTestObject('Page_Sign in to GitHub  GitHub/input_Password'))

WebUI.setText(findTestObject('Page_Sign in to GitHub  GitHub/input_Password'), 'purwokerto2026#')

WebUI.click(findTestObject('Page_Sign in to GitHub  GitHub/input_commit'))

WebUI.setText(findTestObject('Page_GitHub  Where software is built/input_XXXXXX'), '816983')

WebUI.click(findTestObject('Page_GitHub/a_wisnuranantaradityaputra_project1'))

WebUI.click(findTestObject('Page_wisnuranantaradityaputraproject1 tes b_c792f0/svg_octicon octicon-plus AddFileDropdownButton-m'))

WebUI.click(findTestObject('Page_wisnuranantaradityaputraproject1 tes b_c792f0/a__r_o'))

WebUI.click(findTestObject('Page_wisnuranantaradityaputraproject1 tes b_c792f0/div_repo-file-upload-outline'))

WebUI.setText(findTestObject('Page_Upload files  wisnuranantaradityaputra_a83610/input_upload-manifest-files-input'), 'C:\\fakepath\\Tutorial_HTML_2311102013_Wisnu Rananta Raditya Putra.html')

WebUI.click(findTestObject('Page_Upload files  wisnuranantaradityaputra_a83610/button_Commit changes'))

