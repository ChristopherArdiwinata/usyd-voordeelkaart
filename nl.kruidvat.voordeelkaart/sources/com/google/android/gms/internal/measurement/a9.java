package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a9 extends j9 {
    a9(d9 d9Var, String str, Boolean bool, boolean z11) {
        super(d9Var, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.j9
    final /* synthetic */ Object a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (d8.f15326c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (d8.f15327d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f15457b;
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder(str2.length() + 28 + string.length());
        sb2.append("Invalid boolean value for ");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(string);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
