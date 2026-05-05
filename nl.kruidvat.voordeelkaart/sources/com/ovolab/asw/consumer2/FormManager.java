package com.ovolab.asw.consumer2;

import android.content.Context;
import android.content.res.AssetManager;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.utils.StorageManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import v30.b;
import v30.h;
import x60.d;

/* JADX INFO: compiled from: FormManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/ovolab/asw/consumer2/FormManager;", "", "Landroid/content/Context;", "context", "", "formFolder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Ll30/j0;", "fillFormListFromStorage", "()V", "fillFormListFromAssets", "formId", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "getFormById", "(Ljava/lang/String;)Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "updateOrSetFormById", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "", "formList", "Ljava/util/Map;", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class FormManager {
    private final Context context;
    private final String formFolder;
    private final Map<String, Form> formList;
    private final Gson gson;

    public FormManager(Context context, String formFolder) throws IOException {
        s.i(context, "context");
        s.i(formFolder, "formFolder");
        this.context = context;
        this.formFolder = formFolder;
        this.gson = new Gson();
        this.formList = r0.w(r0.i());
        fillFormListFromAssets();
        fillFormListFromStorage();
    }

    private final void fillFormListFromAssets() throws IOException {
        AssetManager assets = this.context.getAssets();
        String[] list = assets.list(this.formFolder);
        if (list != null) {
            for (String str : list) {
                try {
                    Map<String, Form> map = this.formList;
                    Gson gson = this.gson;
                    InputStream inputStreamOpen = assets.open(this.formFolder + File.separator + str);
                    s.h(inputStreamOpen, "open(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, d.UTF_8), 8192);
                    try {
                        String strC = h.c(bufferedReader);
                        b.a(bufferedReader, null);
                        map.put(str, (Form) gson.fromJson(strC, Form.class));
                    } finally {
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    private final void fillFormListFromStorage() {
        File[] dirFromInternalStorage = StorageManager.INSTANCE.getDirFromInternalStorage(this.context, this.formFolder);
        if (dirFromInternalStorage != null) {
            for (File file : dirFromInternalStorage) {
                try {
                    Map<String, Form> map = this.formList;
                    String name = file.getName();
                    Gson gson = this.gson;
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), d.UTF_8), 8192);
                    try {
                        String strC = h.c(bufferedReader);
                        b.a(bufferedReader, null);
                        map.put(name, (Form) gson.fromJson(strC, Form.class));
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b.a(bufferedReader, th2);
                            throw th3;
                        }
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
        }
    }

    public final Form getFormById(String formId) {
        s.i(formId, "formId");
        return this.formList.get(formId);
    }

    public final void updateOrSetFormById(String formId, String form) {
        s.i(formId, "formId");
        s.i(form, "form");
        this.formList.put(formId, (Form) this.gson.fromJson(form, Form.class));
        StorageManager.INSTANCE.saveToInternalStorage(this.context, this.formFolder + '/' + formId, form);
    }
}
