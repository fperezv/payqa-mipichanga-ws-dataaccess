package pe.com.mipichanga.dataaccess.infrastructure.persistence.enums

enum class StoredProcedureParam(val key: String) {

    PAGE("_page"),
    SIZE("_size"),
    SORT_ORDER("_sortOrder"),
    SORT_COLUMN("_sortColumn"),
    FILTER("_filter"),
    DISTRICT_ID("_districtId"),
    TOTAL("_total"),
    DATE("_date"),
    HOURS("_hours"),
    START_HOUR("_startHour"),
    CUSTOMER_ID("_customerId"),
    CREATE_USER_ID("_createUserId");

}