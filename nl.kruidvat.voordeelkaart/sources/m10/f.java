package m10;

import android.net.Uri;
import ve0.v;

/* JADX INFO: compiled from: QueueUrlHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static Uri a(Uri uri, String str) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        if (!encodedQuery.contains("userId=")) {
            encodedQuery = "userId=" + str + "&" + encodedQuery;
        }
        return Uri.parse(new v.a().t(uri.getScheme()).i(uri.getHost()).e(uri.getPath()).f(encodedQuery).c().v().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(android.net.Uri r4, java.lang.String r5) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r4 = r4.getQuery()
            if (r4 != 0) goto Lc
            java.lang.String r4 = ""
        Lc:
            java.lang.String r1 = "userId=%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r1, r5)
            boolean r1 = r4.startsWith(r5)
            r2 = 1
            if (r1 != 0) goto L34
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "&"
            r1.append(r3)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L35
        L34:
            r0 = r2
        L35:
            r4 = r0 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: m10.f.b(android.net.Uri, java.lang.String):boolean");
    }
}
