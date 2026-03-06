import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com')

// Đăng nhập bằng Admin để vào hệ thống [cite: 3880]
WebUI.setText(findTestObject('Page_Login/txt_Username'), 'Admin')

WebUI.setText(findTestObject('Page_Login/txt_Password'), 'admin123')

WebUI.click(findTestObject('Page_Login/btn_Login'))

// Vào menu PIM -> Employee List [cite: 3881]
WebUI.click(findTestObject('Page_Dashboard/mnu_PIM'))

WebUI.click(findTestObject('Page_PIM/mnu_EmployeeList'))

// Nhập từ khóa tìm kiếm [cite: 3882, 3883]
WebUI.setText(findTestObject('Page_PIM/txt_SearchName'), keyword)

WebUI.click(findTestObject('Page_PIM/btn_Search'))

WebUI.delay(2 // Đợi bảng load dữ liệu
    )

// Rẽ nhánh kiểm tra [cite: 3884]
if (shouldFound == 'true') {
    // Verify tên dòng đầu tiên chứa expectedName [cite: 3885]
    WebUI.verifyElementText(findTestObject('Page_PIM/itm_FirstResult'), expectedName) // Verify thông báo không tìm thấy [cite: 3886]
} else {
    WebUI.verifyElementPresent(findTestObject('Page_PIM/lbl_NoRecord'), 5)
}

WebUI.click(findTestObject('Page_Dashboard/lnk_Logout'))

WebUI.closeBrowser()

