package com.ovolab.asw.consumer2.utils;

import android.app.Application;
import com.google.firebase.l;
import eu.f;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AppCheckUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/app/Application;", "Ll30/j0;", "installAppCheckProvider", "(Landroid/app/Application;)V", "consumer2_appRelease"}, k = 2, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class AppCheckUtilsKt {
    public static final void installAppCheckProvider(Application application) {
        s.i(application, "<this>");
        try {
            com.google.firebase.c cVar = com.google.firebase.c.f18974a;
            l.b(cVar, application);
            f.a(cVar).e(iu.b.b());
        } catch (NoClassDefFoundError e11) {
            throw new RuntimeException("MAREMMA BUCAIOLA!!! Did you forget to add Firebase and/or play integrity dependencies? Add them manually to your dependencies if needed or Use Consumer2 lib dependency if you don't; check the README https://gitlab.com/ovolab/aswatson/asw-consumer2-android/-/blob/develop/README.md#15016.", e11);
        }
    }
}
