package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f16891f = new y((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f16894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumMap f16896e;

    y(Boolean bool, int i11, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        this.f16896e = enumMap;
        enumMap.put(mr.r.AD_USER_DATA, d8.h(bool));
        this.f16892a = i11;
        this.f16893b = l();
        this.f16894c = bool2;
        this.f16895d = str;
    }

    static y a(mr.q qVar, int i11) {
        EnumMap enumMap = new EnumMap(mr.r.class);
        enumMap.put(mr.r.AD_USER_DATA, qVar);
        return new y(enumMap, -10, (Boolean) null, (String) null);
    }

    public static y g(String str) {
        if (str == null || str.length() <= 0) {
            return f16891f;
        }
        String[] strArrSplit = str.split(":");
        int i11 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(mr.r.class);
        mr.r[] rVarArrA = c8.DMA.a();
        int length = rVarArrA.length;
        int i12 = 1;
        int i13 = 0;
        while (i13 < length) {
            enumMap.put(rVarArrA[i13], d8.j(strArrSplit[i12].charAt(0)));
            i13++;
            i12++;
        }
        return new y(enumMap, i11, (Boolean) null, (String) null);
    }

    public static y h(Bundle bundle, int i11) {
        if (bundle == null) {
            return new y((Boolean) null, i11, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(mr.r.class);
        for (mr.r rVar : c8.DMA.a()) {
            enumMap.put(rVar, d8.g(bundle.getString(rVar.zze)));
        }
        return new y(enumMap, i11, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean i(Bundle bundle) {
        mr.q qVarG;
        if (bundle == null || (qVarG = d8.g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = qVarG.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    private final String l() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f16892a);
        for (mr.r rVar : c8.DMA.a()) {
            sb2.append(":");
            sb2.append(d8.m((mr.q) this.f16896e.get(rVar)));
        }
        return sb2.toString();
    }

    public final int b() {
        return this.f16892a;
    }

    public final mr.q c() {
        mr.q qVar = (mr.q) this.f16896e.get(mr.r.AD_USER_DATA);
        return qVar == null ? mr.q.UNINITIALIZED : qVar;
    }

    public final boolean d() {
        Iterator it = this.f16896e.values().iterator();
        while (it.hasNext()) {
            if (((mr.q) it.next()) != mr.q.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String e() {
        return this.f16893b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f16893b.equalsIgnoreCase(yVar.f16893b) && Objects.equals(this.f16894c, yVar.f16894c)) {
            return Objects.equals(this.f16895d, yVar.f16895d);
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16896e.entrySet()) {
            String strI = d8.i((mr.q) entry.getValue());
            if (strI != null) {
                bundle.putString(((mr.r) entry.getKey()).zze, strI);
            }
        }
        Boolean bool = this.f16894c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f16895d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final int hashCode() {
        Boolean bool = this.f16894c;
        int i11 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f16895d;
        return this.f16893b.hashCode() + (i11 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final Boolean j() {
        return this.f16894c;
    }

    public final String k() {
        return this.f16895d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(d8.d(this.f16892a));
        for (mr.r rVar : c8.DMA.a()) {
            sb2.append(",");
            sb2.append(rVar.zze);
            sb2.append("=");
            mr.q qVar = (mr.q) this.f16896e.get(rVar);
            if (qVar == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = qVar.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f16894c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f16895d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    private y(EnumMap enumMap, int i11, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(mr.r.class);
        this.f16896e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f16892a = i11;
        this.f16893b = l();
        this.f16894c = bool;
        this.f16895d = str;
    }
}
