package com.ovolab.asw.consumer2.network.network;

import android.content.ContentResolver;
import android.net.Uri;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InputStream;
import jf0.z;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.c0;
import ve0.x;

/* JADX INFO: compiled from: InputStreamRequestBody.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/InputStreamRequestBody;", "Lve0/c0;", "Lve0/x;", "contentType", "Landroid/content/ContentResolver;", "contentResolver", "Landroid/net/Uri;", "uri", "<init>", "(Lve0/x;Landroid/content/ContentResolver;Landroid/net/Uri;)V", "()Lve0/x;", "", "contentLength", "()J", "Ljf0/f;", "sink", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "Lve0/x;", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class InputStreamRequestBody extends c0 {
    private final ContentResolver contentResolver;
    private final x contentType;
    private final Uri uri;

    public InputStreamRequestBody(x contentType, ContentResolver contentResolver, Uri uri) {
        s.i(contentType, "contentType");
        s.i(contentResolver, "contentResolver");
        s.i(uri, "uri");
        this.contentType = contentType;
        this.contentResolver = contentResolver;
        this.uri = uri;
    }

    @Override // ve0.c0
    public long contentLength() {
        return -1L;
    }

    @Override // ve0.c0
    /* JADX INFO: renamed from: contentType, reason: from getter */
    public x getContentType() {
        return this.contentType;
    }

    @Override // ve0.c0
    public void writeTo(jf0.f sink) throws IOException {
        s.i(sink, "sink");
        InputStream inputStreamOpenInputStream = this.contentResolver.openInputStream(this.uri);
        if (inputStreamOpenInputStream == null) {
            throw new IOException("Could not open " + this.uri);
        }
        try {
            sink.Q(z.j(inputStreamOpenInputStream));
            v30.b.a(inputStreamOpenInputStream, null);
        } finally {
        }
    }
}
