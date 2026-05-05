package com.ovolab.asw.consumer2.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.PrintWriter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: StorageManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u0017J!\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\"J\u0015\u0010+\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\"J+\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J1\u00103\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u00104J%\u00103\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00062\u0006\u00102\u001a\u00020\b¢\u0006\u0004\b3\u00105J\u001d\u00106\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b:\u00109J\u001f\u0010<\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b>\u0010=J\u0015\u0010?\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b?\u0010\"J\u0015\u0010@\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b@\u0010\"J\u0017\u0010A\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bA\u00109J\u001f\u0010B\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bB\u00107J\u0015\u0010C\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bC\u0010\"J5\u0010F\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010Dj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`E2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bF\u0010GJ=\u0010I\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000b2&\u0010H\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010Dj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`E¢\u0006\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010LR\u0014\u0010N\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010LR\u0014\u0010O\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010LR\u0014\u0010P\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010LR\u0014\u0010Q\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010LR\u0014\u0010R\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010LR\u0014\u0010S\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010L¨\u0006T"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/StorageManager;", "", "<init>", "()V", "Ljava/io/File;", "file", "", "content", "", "saveFile", "(Ljava/io/File;Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "filename", "saveToInternalStorage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "getFileFromInternalStorage", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "directory", "", "getDirFromInternalStorage", "(Landroid/content/Context;Ljava/lang/String;)[Ljava/io/File;", "hasCredentials", "(Landroid/content/Context;)Z", "encryptedKey", "loggingEnabled", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "getCredentials", "(Landroid/content/Context;Ljava/lang/String;Z)Lcom/ovolab/asw/consumer2/utils/Credentials;", "credentials", "Ll30/j0;", "saveCredentials", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/utils/Credentials;Ljava/lang/String;)V", "removeCredentials", "(Landroid/content/Context;)V", "hasSocialCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "getSocialCredentials", "(Landroid/content/Context;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "socialCredentials", "saveSocialCredentials", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/utils/SocialCredentials;Ljava/lang/String;)V", "removeSocialCredentials", "removeUser", "key", "getData", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "getBooleanData", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "value", "saveData", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/content/Context;Ljava/lang/String;Z)V", "removeData", "(Landroid/content/Context;Ljava/lang/String;)V", "getToken", "(Landroid/content/Context;)Ljava/lang/String;", "getGuestToken", "token", "saveToken", "(Landroid/content/Context;Ljava/lang/Object;)V", "saveGuestToken", "removeToken", "removeGuestToken", "getConfigFilename", "saveConfigFilename", "removeConfigFilename", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getUsersTransactionIDs", "(Landroid/content/Context;)Ljava/util/HashMap;", "transaction", "saveUsersTransactionIDs", "(Landroid/content/Context;Ljava/util/HashMap;)V", "TAG", "Ljava/lang/String;", "CREDENTIALS_KEY", "SOCIAL_CREDENTIALS_KEY", "LOGIN_TOKEN_KEY", "GUEST_TOKEN_KEY", "CONFIG_FILENAME_KEY", "USER_KEY", "algorithm", "utils_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class StorageManager {
    private static final String CONFIG_FILENAME_KEY = "config_filename_key";
    private static final String CREDENTIALS_KEY = "credentials_key";
    private static final String GUEST_TOKEN_KEY = "guest_token";
    public static final StorageManager INSTANCE = new StorageManager();
    private static final String LOGIN_TOKEN_KEY = "login_token";
    private static final String SOCIAL_CREDENTIALS_KEY = "asw_consumer_social_credentials_key";
    private static final String TAG = "StorageManager";
    public static final String USER_KEY = "asw_consumer_key_user";
    private static final String algorithm;

    static {
        algorithm = Build.VERSION.SDK_INT >= 26 ? "AES_128/CBC/PKCS5PADDING" : "AES/CBC/PKCS5PADDING";
    }

    private StorageManager() {
    }

    public static /* synthetic */ boolean getBooleanData$default(StorageManager storageManager, Context context, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return storageManager.getBooleanData(context, str, z11);
    }

    public static /* synthetic */ String getData$default(StorageManager storageManager, Context context, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return storageManager.getData(context, str, str2);
    }

    public static /* synthetic */ void saveData$default(StorageManager storageManager, Context context, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        storageManager.saveData(context, str, str2, str3);
    }

    private final boolean saveFile(File file, String content) {
        try {
            PrintWriter printWriter = new PrintWriter(file);
            try {
                printWriter.println(content);
                j0 j0Var = j0.f45804a;
                v30.b.a(printWriter, null);
                return true;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean getBooleanData(Context context, String key, boolean defaultValue) {
        s.i(context, "context");
        s.i(key, "key");
        return o9.b.a(context).getBoolean(key, defaultValue);
    }

    public final String getConfigFilename(Context context) {
        s.i(context, "context");
        return o9.b.a(context).getString(CONFIG_FILENAME_KEY, null);
    }

    public final Credentials getCredentials(Context context, String encryptedKey, boolean loggingEnabled) {
        Credentials credentials;
        Exception exc;
        s.i(context, "context");
        if (hasCredentials(context)) {
            SharedPreferences sharedPreferencesA = o9.b.a(context);
            String string = sharedPreferencesA.getString(CREDENTIALS_KEY, null);
            if (loggingEnabled) {
                Log.d(TAG, "Loaded credentials from " + sharedPreferencesA);
                Log.d(TAG, "Name " + context.getPackageName());
                Log.d(TAG, "" + string);
            }
            Gson gson = new Gson();
            if (encryptedKey != null) {
                String strB = p00.c.b(new p00.c(encryptedKey, algorithm), string == null ? "" : string, null, null, 6, null);
                try {
                    credentials = (Credentials) gson.fromJson(strB, Credentials.class);
                } catch (Exception e11) {
                    if (loggingEnabled) {
                        e11.printStackTrace();
                    }
                    credentials = null;
                }
                if ((credentials != null ? credentials.getUsername() : null) != null && credentials.getPassword() != null) {
                    return credentials;
                }
                try {
                    MinifiedCredentials minifiedCredentials = (MinifiedCredentials) gson.fromJson(strB, MinifiedCredentials.class);
                    Credentials credentials2 = new Credentials(minifiedCredentials != null ? minifiedCredentials.getA() : null, minifiedCredentials != null ? minifiedCredentials.getB() : null);
                    try {
                        saveCredentials(context, credentials2, encryptedKey);
                        return credentials2;
                    } catch (Exception e12) {
                        exc = e12;
                        credentials = credentials2;
                        if (!loggingEnabled) {
                            return credentials;
                        }
                        exc.printStackTrace();
                        return credentials;
                    }
                } catch (Exception e13) {
                    exc = e13;
                }
            }
        }
        return null;
    }

    public final String getData(Context context, String key, String encryptedKey) {
        s.i(context, "context");
        s.i(key, "key");
        String string = o9.b.a(context).getString(key, null);
        return (encryptedKey == null || string == null || string.length() == 0) ? string : p00.c.b(new p00.c(encryptedKey, algorithm), string, null, null, 6, null);
    }

    public final File[] getDirFromInternalStorage(Context context, String directory) {
        s.i(context, "context");
        s.i(directory, "directory");
        File file = new File(context.getFilesDir(), directory);
        if (file.exists() && file.isDirectory()) {
            return file.listFiles();
        }
        return null;
    }

    public final File getFileFromInternalStorage(Context context, String filename) {
        s.i(context, "context");
        s.i(filename, "filename");
        File file = new File(context.getFilesDir(), filename);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final String getGuestToken(Context context) {
        s.i(context, "context");
        return o9.b.a(context).getString(GUEST_TOKEN_KEY, null);
    }

    public final SocialCredentials getSocialCredentials(Context context, String encryptedKey) {
        s.i(context, "context");
        if (hasSocialCredentials(context)) {
            String string = o9.b.a(context).getString(CREDENTIALS_KEY, null);
            Gson gson = new Gson();
            if (encryptedKey != null) {
                p00.c cVar = new p00.c(encryptedKey, algorithm);
                if (string == null) {
                    string = "";
                }
                return (SocialCredentials) gson.fromJson(p00.c.b(cVar, string, null, null, 6, null), SocialCredentials.class);
            }
        }
        return null;
    }

    public final String getToken(Context context) {
        s.i(context, "context");
        return o9.b.a(context).getString(LOGIN_TOKEN_KEY, null);
    }

    public final HashMap<String, String> getUsersTransactionIDs(Context context) {
        s.i(context, "context");
        String string = o9.b.a(context).getString("transaction_list", null);
        if (string == null || string.length() == 0) {
            return null;
        }
        return (HashMap) new Gson().fromJson(string, new TypeToken<HashMap<String, String>>() { // from class: com.ovolab.asw.consumer2.utils.StorageManager.getUsersTransactionIDs.1
        }.getType());
    }

    public final boolean hasCredentials(Context context) {
        s.i(context, "context");
        return o9.b.a(context).contains(CREDENTIALS_KEY);
    }

    public final boolean hasSocialCredentials(Context context) {
        s.i(context, "context");
        return o9.b.a(context).contains(SOCIAL_CREDENTIALS_KEY);
    }

    public final void removeConfigFilename(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(CONFIG_FILENAME_KEY);
        editorEdit.commit();
    }

    public final void removeCredentials(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(CREDENTIALS_KEY);
        editorEdit.commit();
    }

    public final void removeData(Context context, String key) {
        s.i(context, "context");
        s.i(key, "key");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(key);
        editorEdit.commit();
    }

    public final void removeGuestToken(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(GUEST_TOKEN_KEY);
        editorEdit.commit();
    }

    public final void removeSocialCredentials(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(SOCIAL_CREDENTIALS_KEY);
        editorEdit.commit();
    }

    public final void removeToken(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(LOGIN_TOKEN_KEY);
        editorEdit.commit();
    }

    public final void removeUser(Context context) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.remove(USER_KEY);
        editorEdit.commit();
    }

    public final void saveConfigFilename(Context context, String filename) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        if (filename == null) {
            removeConfigFilename(context);
            return;
        }
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putString(CONFIG_FILENAME_KEY, filename);
        editorEdit.commit();
    }

    public final void saveCredentials(Context context, Credentials credentials, String encryptedKey) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        String json = new Gson().toJson(credentials);
        s.h(json, "toJson(...)");
        if (encryptedKey != null) {
            String strD = p00.c.d(new p00.c(encryptedKey, algorithm), json, null, null, 6, null);
            s.f(sharedPreferencesA);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString(CREDENTIALS_KEY, strD);
            editorEdit.commit();
        }
    }

    public final void saveData(Context context, String key, String value, String encryptedKey) {
        s.i(context, "context");
        s.i(key, "key");
        s.i(value, "value");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        if (encryptedKey != null) {
            value = p00.c.d(new p00.c(encryptedKey, algorithm), value, null, null, 6, null);
        }
        sharedPreferencesA.edit().putString(key, value).commit();
    }

    public final void saveGuestToken(Context context, Object token) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        if (token == null) {
            removeGuestToken(context);
            return;
        }
        String json = new Gson().toJson(token);
        s.h(json, "toJson(...)");
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putString(GUEST_TOKEN_KEY, json);
        editorEdit.commit();
    }

    public final void saveSocialCredentials(Context context, SocialCredentials socialCredentials, String encryptedKey) {
        s.i(context, "context");
        s.i(socialCredentials, "socialCredentials");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        String json = new Gson().toJson(socialCredentials);
        s.h(json, "toJson(...)");
        if (encryptedKey != null) {
            String strD = p00.c.d(new p00.c(encryptedKey, algorithm), json, null, null, 6, null);
            s.f(sharedPreferencesA);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString(SOCIAL_CREDENTIALS_KEY, strD);
            editorEdit.commit();
        }
    }

    public final boolean saveToInternalStorage(Context context, String filename, String content) {
        s.i(context, "context");
        s.i(filename, "filename");
        s.i(content, "content");
        File file = new File(context.getFilesDir(), filename);
        if (file.exists()) {
            return saveFile(file, content);
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return saveFile(file, content);
        }
        if (parentFile.exists()) {
            return INSTANCE.saveFile(file, content);
        }
        if (parentFile.mkdirs()) {
            return INSTANCE.saveFile(file, content);
        }
        return false;
    }

    public final void saveToken(Context context, Object token) {
        s.i(context, "context");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        if (token == null) {
            removeToken(context);
            return;
        }
        String json = new Gson().toJson(token);
        s.h(json, "toJson(...)");
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putString(LOGIN_TOKEN_KEY, json);
        editorEdit.commit();
    }

    public final void saveUsersTransactionIDs(Context context, HashMap<String, String> transaction) {
        s.i(context, "context");
        if (transaction != null) {
            SharedPreferences sharedPreferencesA = o9.b.a(context);
            String json = new Gson().toJson(transaction);
            if (json != null) {
                s.f(sharedPreferencesA);
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                editorEdit.putString("transaction_list", json);
                editorEdit.commit();
            }
        }
    }

    public final void saveData(Context context, String key, boolean value) {
        s.i(context, "context");
        s.i(key, "key");
        SharedPreferences sharedPreferencesA = o9.b.a(context);
        s.f(sharedPreferencesA);
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putBoolean(key, value);
        editorEdit.commit();
    }
}
