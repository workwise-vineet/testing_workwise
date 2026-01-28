package pomPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CreateRFQ {

WebDriver G_driver;

//Constructor
    public CreateRFQ(WebDriver L_driver){
        this.G_driver = L_driver;
    }


    //Locators
    By search_field = By.xpath("//input[@id='search']");
    By fireHose_dropDown = By.xpath("//h3[normalize-space()='FIRE HOSE']");
    By searchVendor_filter = By.xpath("//input[@placeholder='Search vendors']");
    By checkbox_select = By.xpath("//div[@class='mdl-con-top']//input[@type='checkbox']");
    By btn_addVendorRFQ = By.xpath("//a[normalize-space()='Add 1 Vendors To RFQ']");
    By btn_viewCurDraft = By.xpath(" //a[@role='button']");
    By product_details = By.cssSelector(".d-flex.justify-content-between.w-100.align-items-center");
    By open_filtersBtn = By.xpath("//button[@class='minimal-btn']");
    By product_CountryFilter = By.cssSelector("div[class='accordion-body'] div[id='country'] div[class='css-19bb58m']");
    By product_StateFilter = By.cssSelector("div[id='state'] div[class='css-19bb58m']");
    By product_cityFilter = By.cssSelector("div[id='city'] div[class='css-19bb58m']");
    By product_myVendorFilter = By.cssSelector("div[class='accordion-body'] div[id='vendor_info'] div[class='css-19bb58m']");
    By product_vendorTypeFilter = By.cssSelector("div[class='accordion-body'] div[id='vendor_type'] div[class='css-19bb58m']");
    By product_preWorkedWith = By.cssSelector("div[class='accordion-body'] div[id='prev_worked_with'] div[class='css-hlgwow']");
    By product_vendorApprovedby = By.cssSelector("div[class='accordion-body'] div[id='vendor_approved_by'] div[class='css-19bb58m']"); //Currently not used in the script
    By product_productMake = By.cssSelector("div[id='productMakes'] div[class='css-19bb58m']");//Currently not used in the script
    By product_sizeField = By.xpath("//textarea[@id='product_size']");
    By product_specificationField = By.xpath("//textarea[@id='product_specification']");
    By product_quantity = By.xpath("//input[@id='quantity']");
    By product_unit = By.xpath("//input[@id='unit']");
    By product_comment = By.xpath("//input[@id='comment']");
    By product_tdsFileupload = By.xpath("//label[@class='upload uploadInlineFile d-flex align-items-center']");
    By product_qapFileupload = By.xpath("//label[normalize-space()='Upload QAP']");
    By product_specificationFileupload = By.xpath("//label[@class='upload uploadInlineFile']");
    By product_addVariantButton = By.xpath("//button[normalize-space()='Add variant']");
    By product_removeButton = By.cssSelector(".upload.btn.btn-danger.pt-2.btn-sm");
    By product_addclausesBtn = By.xpath("//button[normalize-space()='Add Clauses']");
    By product_textclauseArea = By.xpath("//textarea[contains(@placeholder,'Message')]");
    By product_textclauseFileupload = By.xpath("//div[@role='button']");
    By product_AddBulkClausesBtn = By.cssSelector("#react-aria7923411802-«r0»-tab-bulkclause");
    By product_uploadFileArea = By.cssSelector(".file-drop-area.text-center.rounded.py-1");
    By product_bulkclausesUploadBtn = By.xpath("//button[@class=\"btn btn-primary p-2\"]");
    By product_bulkclausescloseBtn = By.xpath("//button[normalize-space()='Close']");
    By suggestTerms_checkbox1 = By.cssSelector("#term-1");
    By suggestTerms_checkbox2 = By.cssSelector("#term-2");
    By suggestTerms_checkbox5 = By.cssSelector("#term-5");
    By suggestTerms_checkbox7 = By.cssSelector("#term-7");
    By suggestTerms_checkbox8 = By.cssSelector("#term-8");
    By addYourTerms_textArea = By.xpath("//textarea[@id='comment']");
    By getAddYourTerms_fileUpload = By.xpath("//input[@id='customFile']");
    By buyerEmail_text = By.xpath("//input[@id='response_email']");
    By contactPerson_nameField = By.xpath("//input[@id='contact_name']");
    By countryCode_dropdown =  By.xpath("//select[@name='countryCode']");
    By contact_numberField = By.xpath("//input[@placeholder='Enter mobile number']");
    By company_nameField = By.xpath("//input[@class='form-control bg-light']"); //Can't change the Company Name, So don't need to change the input.
    By rfq_typeDropdown = By.xpath("//select[@id='rfq_type']");
    By procurement_EndDateField = By.xpath("//input[@id='bid_end_date']");
    By reverseAuction_Dropdown = By.xpath("//select[@id='reverse_auction']");
    By reverseAuction_startDate = By.xpath("//input[@name='ra_start_date']");
    By reverseAuction_endDate = By.xpath("//input[@name='ra_end_date']");
    By deliveryLocation_textArea =  By.xpath("//input[@id='location']");
    By saveChanges_Btn = By.xpath("//button[normalize-space()='Save Changes']");
    By createRfq_Btn = By.xpath("//button[@type='submit']");



    //Action Methods
    public void searchField (String user){
        G_driver.findElement(search_field).sendKeys(user);
    }

    public void fireHose(){G_driver.findElement(fireHose_dropDown).click();}

    public void searchVendor(String vendorName){
        G_driver.findElement(searchVendor_filter).sendKeys(vendorName);
    }

    public void vendorCheckBox(){G_driver.findElement(checkbox_select).click();}

    public void addVendorRFQ(){G_driver.findElement(btn_addVendorRFQ).click();}

    public void viewDraft(){G_driver.findElement(btn_viewCurDraft).click();}

    public void productDetail(){G_driver.findElement(product_details).click();}

    public void openProductFilter(){G_driver.findElement(open_filtersBtn).click();}

    public void selectCountry(String countryName) {
        WebElement countryFilter = G_driver.findElement(product_CountryFilter);
        Select select = new Select(countryFilter);
        select.selectByVisibleText(countryName);
    }

    public void selectState(String stateName){
        WebElement stateFilter = G_driver.findElement(product_StateFilter);
        Select select1 = new Select(stateFilter);
        select1.selectByVisibleText(stateName);
    }

    public void selectCity(String cityName){
        WebElement cityFilter = G_driver.findElement(product_cityFilter);
        Select select2 = new Select(cityFilter);
        select2.selectByVisibleText(cityName);
    }

    public void myVendorfilter(String myvendor){
        WebElement MyVendor = G_driver.findElement(product_myVendorFilter);
        Select select3 = new Select(MyVendor);
        select3.selectByVisibleText(myvendor);
    }

    public void vendorType(String vendortype){
        WebElement drpVendorType = G_driver.findElement(product_vendorTypeFilter);
        Select select4 = new Select(drpVendorType);
        select4.selectByVisibleText(vendortype);
    }

    public void workWith(String preWorkedWith){
        WebElement drpPreWorkedWith = G_driver.findElement(product_preWorkedWith);
        Select select5 = new Select(drpPreWorkedWith);
        select5.selectByVisibleText(preWorkedWith);
    }

    public void approvedBy(String vendorApprovedBy){
        WebElement drpVendorApprovedBy = G_driver.findElement(product_vendorApprovedby);
        Select select6 = new Select(drpVendorApprovedBy);
        select6.selectByVisibleText(vendorApprovedBy);
    }

    public void setProduct_productMake(String productMake){
        WebElement drpProductMake = G_driver.findElement(product_productMake);
        Select select7 = new Select(drpProductMake);
        select7.selectByVisibleText(productMake);
    }

    public void setProduct_sizeField(String textSizeFiled){
        G_driver.findElement(product_sizeField).sendKeys(textSizeFiled);
    }

    public void setProduct_specificationField(String textSpecField){
        G_driver.findElement(product_specificationField).sendKeys(textSpecField);
    }

    public void setProduct_quantity(String textQuantity){
        G_driver.findElement(product_quantity).sendKeys(textQuantity);
    }

    public void setProduct_unit(String textUnit){
        G_driver.findElement(product_unit).sendKeys(textUnit);
    }

    public void setProduct_comment(String textProductComment){
        G_driver.findElement(product_comment).sendKeys(textProductComment);
    }

    public void setProduct_tdsFileupload(String tdsUpload){
        G_driver.findElement(product_tdsFileupload).sendKeys(tdsUpload);
    }

    public void setProduct_qapFileupload(String qapUpload){
        G_driver.findElement(product_qapFileupload).sendKeys(qapUpload);
    }

    public void specificationFileUpload(String specsUpload){
        G_driver.findElement(product_specificationFileupload).sendKeys(specsUpload);
    }

    public void setProduct_addVariantButton(){
        G_driver.findElement(product_addVariantButton).click();
    }

    public void setProduct_removeButton(){
        G_driver.findElement(product_removeButton).click();
    }

    public void setProduct_addclausesBtn(){
        G_driver.findElement(product_addclausesBtn).click();
    }

    public void setProduct_textclauseArea(String textTechClause){
        G_driver.findElement(product_textclauseArea).sendKeys(textTechClause);
    }

    public void setProduct_textclauseFileupload(String clauseFileUpload){
        G_driver.findElement(product_textclauseFileupload).sendKeys(clauseFileUpload);
    }

    public void setProduct_AddBulkClausesBtn(){
        G_driver.findElement(product_AddBulkClausesBtn).click();
    }

    public void setProduct_uploadFileArea(String filePath){
        G_driver.findElement(product_uploadFileArea).sendKeys(filePath);
    }

    public void setProduct_bulkclausesUploadBtn(){
        G_driver.findElement(product_bulkclausesUploadBtn).click();
    }

    public void setProduct_bulkclausescloseBtn(){
        G_driver.findElement(product_bulkclausescloseBtn).click();
    }

    public void setSuggestTerms_checkbox1(){
        G_driver.findElement(suggestTerms_checkbox1).click();
    }

    public void setSuggestTerms_checkbox2(){
        G_driver.findElement(suggestTerms_checkbox2).click();
    }

    public void setSuggestTerms_checkbox5(){
        G_driver.findElement(suggestTerms_checkbox5).click();
    }

    public void setSuggestTerms_checkbox7(){
        G_driver.findElement(suggestTerms_checkbox7).click();
    }

    public void setSuggestTerms_checkbox8(){
        G_driver.findElement(suggestTerms_checkbox8).click();
    }

    public void setAddYourTerms_textArea(String txtTerms){
        G_driver.findElement(addYourTerms_textArea).sendKeys(txtTerms);
    }

    public void setGetAddYourTerms_fileUpload(String filePath){
        G_driver.findElement(getAddYourTerms_fileUpload).sendKeys(filePath);
    }

    public void setBuyerEmail_text(String txtBuyerEmail){
        G_driver.findElement(buyerEmail_text).sendKeys(txtBuyerEmail);
    }

    public void setContactPerson_nameField(String txtContactPerson){
        G_driver.findElement(contactPerson_nameField).sendKeys(txtContactPerson);
    }

    public void setCountryCode_dropdown(String countryCodeDropdown){
        WebElement drpCountryCode = G_driver.findElement(countryCode_dropdown);
        Select selectCountryCode = new Select(drpCountryCode);
        selectCountryCode.selectByVisibleText(countryCodeDropdown);
    }

    public void setContact_numberField(String contactNumberField){
        G_driver.findElement(contact_numberField).sendKeys(contactNumberField);
    }

    public void setCompany_nameField(String companyNameField){
        G_driver.findElement(company_nameField).sendKeys(companyNameField);
    }

    public void setRfq_typeDropdown(String rfqTypeDropdown){
        WebElement drpRfqType = G_driver.findElement(rfq_typeDropdown);
        Select selectRfqTypeDropdown = new Select(drpRfqType);
        selectRfqTypeDropdown.selectByVisibleText(rfqTypeDropdown);
    }

    public void setProcurement_EndDateField(String procurementEndDateCalender){
        G_driver.findElement(procurement_EndDateField).sendKeys(procurementEndDateCalender);
    }

    public void setReverseAuction_Dropdown(String reverseAuctionDropdown){
        WebElement drpRevAuction = G_driver.findElement(reverseAuction_Dropdown);
        Select enableRevAuc = new Select(drpRevAuction);
        enableRevAuc.selectByVisibleText(reverseAuctionDropdown);
    }

    public void setReverseAuction_startDate(String reverseAuctionStartDate){
        G_driver.findElement(reverseAuction_startDate).sendKeys(reverseAuctionStartDate);
    }

    public void setReverseAuction_endDate(String reverseAuctionEndDate){
        G_driver.findElement(reverseAuction_endDate).sendKeys(reverseAuctionEndDate);
    }

    public void setDeliveryLocation_textArea(String deliveryLocationTextArea){
        G_driver.findElement(deliveryLocation_textArea).sendKeys(deliveryLocationTextArea);
    }

    public void setSaveChanges_Btn(String saveChangesBtn){
        G_driver.findElement(saveChanges_Btn).click();
    }

    public void refreshPage(){
        G_driver.navigate().refresh(); //It will refresh the Page to check the changes are saved successfully or not.
    }

    public void setCreateRfq_Btn(){
        G_driver.findElement(createRfq_Btn).click();
    }




}
