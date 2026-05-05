package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import rw.h;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : "";
    }

    public static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    public static /* synthetic */ String d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    private static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rw.c.c());
        arrayList.add(wv.f.g());
        arrayList.add(rw.h.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(rw.h.b("fire-core", "22.0.1"));
        arrayList.add(rw.h.b("device-name", e(Build.PRODUCT)));
        arrayList.add(rw.h.b("device-model", e(Build.DEVICE)));
        arrayList.add(rw.h.b("device-brand", e(Build.BRAND)));
        arrayList.add(rw.h.c("android-target-sdk", new h.a() { // from class: com.google.firebase.h
            @Override // rw.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(rw.h.c("android-min-sdk", new h.a() { // from class: com.google.firebase.i
            @Override // rw.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(rw.h.c("android-platform", new h.a() { // from class: com.google.firebase.j
            @Override // rw.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        arrayList.add(rw.h.c("android-installer", new h.a() { // from class: com.google.firebase.k
            @Override // rw.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        String strA = rw.e.a();
        if (strA != null) {
            arrayList.add(rw.h.b("kotlin", strA));
        }
        return arrayList;
    }
}
