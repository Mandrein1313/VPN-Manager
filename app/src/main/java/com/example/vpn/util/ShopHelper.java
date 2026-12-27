package com.example.vpn.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/**
 * เปิดหน้าร้านค้าในเบราว์เซอร์
 * URL ไม่ถูกแสดงบนหน้าจอแอป — ผู้ใช้เห็นแค่ปุ่ม "ร้านค้า"
 */
public final class ShopHelper {

    private ShopHelper() {}

    /** สร้าง URL แบบแยกชิ้น เพื่อไม่ให้โผล่เป็นสตริงยาวชัดเจนในที่เดียว */
    private static String buildStoreUrl() {
        // ชิ้นส่วนโดเมน / path (ไม่แสดงใน UI)
        final String a = "https://";
        final String b = "mandrein1313";
        final String c = ".github.io";
        final String d = "/aegisvpn-web/";
        return a + b + c + d;
    }

    /**
     * เปิดร้านค้าด้วยเบราว์เซอร์ภายนอก
     * ไม่แสดง URL เป็นข้อความในแอป
     */
    public static void openStore(Context context) {
        if (context == null) return;
        try {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(buildStoreUrl()));
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(i);
        } catch (Exception e) {
            StyledToast.error(context, "เปิดร้านค้าไม่ได้");
        }
    }
}
