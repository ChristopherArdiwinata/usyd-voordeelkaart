package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.c;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.b0;
import com.bumptech.glide.load.resource.bitmap.d0;
import com.bumptech.glide.load.resource.bitmap.f0;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.load.resource.bitmap.i0;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.load.resource.bitmap.z;
import fo.f;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import pn.a;
import pn.b;
import pn.d;
import pn.e;
import pn.g;
import pn.l;
import pn.t;
import pn.u;
import pn.v;
import pn.w;
import pn.x;
import pn.y;
import pn.z;
import qn.a;
import qn.b;
import qn.c;
import qn.d;
import qn.e;
import sn.a;

/* JADX INFO: compiled from: RegistryFactory.java */
/* JADX INFO: loaded from: classes3.dex */
final class i {

    /* JADX INFO: compiled from: RegistryFactory.java */
    class a implements f.b<Registry> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f14010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f14011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ yn.a f14012d;

        a(b bVar, List list, yn.a aVar) {
            this.f14010b = bVar;
            this.f14011c = list;
            this.f14012d = aVar;
        }

        @Override // fo.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f14009a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            ka.a.c("Glide registry");
            this.f14009a = true;
            try {
                return i.a(this.f14010b, this.f14011c, this.f14012d);
            } finally {
                this.f14009a = false;
                ka.a.f();
            }
        }
    }

    static Registry a(b bVar, List<yn.b> list, yn.a aVar) {
        mn.d dVarF = bVar.f();
        mn.b bVarE = bVar.e();
        Context applicationContext = bVar.i().getApplicationContext();
        e eVarG = bVar.i().g();
        Registry registry = new Registry();
        b(applicationContext, registry, dVarF, bVarE, eVarG);
        c(applicationContext, bVar, registry, list, aVar);
        return registry;
    }

    private static void b(Context context, Registry registry, mn.d dVar, mn.b bVar, e eVar) {
        jn.i hVar;
        jn.i f0Var;
        String str;
        Registry registry2;
        registry.o(new DefaultImageHeaderParser());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            registry.o(new s());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listG = registry.g();
        vn.a aVar = new vn.a(context, listG, dVar, bVar);
        jn.i<ParcelFileDescriptor, Bitmap> iVarM = i0.m(dVar);
        p pVar = new p(registry.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (i11 < 28 || !eVar.a(c.b.class)) {
            hVar = new com.bumptech.glide.load.resource.bitmap.h(pVar);
            f0Var = new f0(pVar, bVar);
        } else {
            f0Var = new z();
            hVar = new com.bumptech.glide.load.resource.bitmap.i();
        }
        if (i11 >= 28) {
            registry.e("Animation", InputStream.class, Drawable.class, tn.c.f(listG, bVar));
            registry.e("Animation", ByteBuffer.class, Drawable.class, tn.c.a(listG, bVar));
        }
        tn.g gVar = new tn.g(context);
        com.bumptech.glide.load.resource.bitmap.c cVar = new com.bumptech.glide.load.resource.bitmap.c(bVar);
        wn.a aVar2 = new wn.a();
        wn.d dVar2 = new wn.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.c(ByteBuffer.class, new pn.c()).c(InputStream.class, new v(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, hVar).e("Bitmap", InputStream.class, Bitmap.class, f0Var);
        if (ParcelFileDescriptorRewinder.c()) {
            str = "Animation";
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new b0(pVar));
        } else {
            str = "Animation";
        }
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, i0.c(dVar));
        String str2 = str;
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, iVarM).b(Bitmap.class, Bitmap.class, x.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new h0()).d(Bitmap.class, cVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, hVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, f0Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, iVarM)).d(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(dVar, cVar)).e(str2, InputStream.class, vn.c.class, new vn.j(listG, aVar, bVar)).e(str2, ByteBuffer.class, vn.c.class, aVar).d(vn.c.class, new vn.d()).b(hn.a.class, hn.a.class, x.a.a()).e("Bitmap", hn.a.class, Bitmap.class, new vn.h(dVar)).a(Uri.class, Drawable.class, gVar).a(Uri.class, Bitmap.class, new d0(gVar, dVar)).p(new a.C1056a()).b(File.class, ByteBuffer.class, new d.b()).b(File.class, InputStream.class, new g.e()).a(File.class, File.class, new un.a()).b(File.class, ParcelFileDescriptor.class, new g.b()).b(File.class, File.class, x.a.a()).p(new k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry2 = registry;
            registry2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
        }
        pn.p<Integer, InputStream> pVarG = pn.f.g(context);
        pn.p<Integer, AssetFileDescriptor> pVarC = pn.f.c(context);
        pn.p<Integer, Drawable> pVarE = pn.f.e(context);
        Class cls = Integer.TYPE;
        registry2.b(cls, InputStream.class, pVarG).b(Integer.class, InputStream.class, pVarG).b(cls, AssetFileDescriptor.class, pVarC).b(Integer.class, AssetFileDescriptor.class, pVarC).b(cls, Drawable.class, pVarE).b(Integer.class, Drawable.class, pVarE).b(Uri.class, InputStream.class, u.f(context)).b(Uri.class, AssetFileDescriptor.class, u.e(context));
        t.c cVar2 = new t.c(resources);
        t.a aVar3 = new t.a(resources);
        t.b bVar2 = new t.b(resources);
        registry2.b(Integer.class, Uri.class, cVar2).b(cls, Uri.class, cVar2).b(Integer.class, AssetFileDescriptor.class, aVar3).b(cls, AssetFileDescriptor.class, aVar3).b(Integer.class, InputStream.class, bVar2).b(cls, InputStream.class, bVar2);
        registry2.b(String.class, InputStream.class, new e.c()).b(Uri.class, InputStream.class, new e.c()).b(String.class, InputStream.class, new w.c()).b(String.class, ParcelFileDescriptor.class, new w.b()).b(String.class, AssetFileDescriptor.class, new w.a()).b(Uri.class, InputStream.class, new a.c(context.getAssets())).b(Uri.class, AssetFileDescriptor.class, new a.b(context.getAssets())).b(Uri.class, InputStream.class, new b.a(context)).b(Uri.class, InputStream.class, new c.a(context));
        if (i11 >= 29) {
            registry2.b(Uri.class, InputStream.class, new d.c(context));
            registry2.b(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        boolean zA = eVar.a(c.e.class);
        registry2.b(Uri.class, InputStream.class, new y.d(contentResolver, zA)).b(Uri.class, ParcelFileDescriptor.class, new y.b(contentResolver, zA)).b(Uri.class, AssetFileDescriptor.class, new y.a(contentResolver, zA)).b(Uri.class, InputStream.class, new z.a()).b(URL.class, InputStream.class, new e.a()).b(Uri.class, File.class, new l.a(context)).b(pn.h.class, InputStream.class, new a.C0985a()).b(byte[].class, ByteBuffer.class, new b.a()).b(byte[].class, InputStream.class, new b.d()).b(Uri.class, Uri.class, x.a.a()).b(Drawable.class, Drawable.class, x.a.a()).a(Drawable.class, Drawable.class, new tn.h()).q(Bitmap.class, BitmapDrawable.class, new wn.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new wn.c(dVar, aVar2, dVar2)).q(vn.c.class, byte[].class, dVar2);
        jn.i<ByteBuffer, Bitmap> iVarD = i0.d(dVar);
        registry2.a(ByteBuffer.class, Bitmap.class, iVarD);
        registry2.a(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, iVarD));
    }

    private static void c(Context context, b bVar, Registry registry, List<yn.b> list, yn.a aVar) {
        for (yn.b bVar2 : list) {
            try {
                bVar2.b(context, bVar, registry);
            } catch (AbstractMethodError e11) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar2.getClass().getName(), e11);
            }
        }
        if (aVar != null) {
            aVar.a(context, bVar, registry);
        }
    }

    static f.b<Registry> d(b bVar, List<yn.b> list, yn.a aVar) {
        return new a(bVar, list, aVar);
    }
}
