package com.subwayisland.map;

import E1.h;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.List;
import p016g1.C0128b;
import p028k1.m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class NavRecon {
    public static final NavRecon INSTANCE = new NavRecon();
    private static final List<String> CANDIDATES = m.Y("com.baidu.navisdk.adapter.BaiduNaviManagerFactory", "com.baidu.navisdk.adapter.BNRouteGuideManager", "com.baidu.navisdk.comapi.routeguide.RouteGuideParams", "com.baidu.navisdk.module.ugc.model.NaviInfo", "com.baidu.navisdk.adapter.struct.BNaviGuidanceInfo", "com.amap.api.navi.AMapNavi", "com.amap.api.navi.model.NaviInfo", "com.amap.api.navi.model.AMapNaviGuide", "com.autonavi.bundle.navi.internal.NaviServiceImpl", "com.autonavi.navi.NaviServiceImpl");
    private static final h KEYWORDS = new h("(?i)(navi|guide|station|subway|transit|route|line|next|arrive|eta)");
    public static final int $stable = 8;

    private NavRecon() {
    }

    public final void installIfEnabled(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        i.e(loadPackageParam, "lpparam");
        List list = C0128b.f2601a;
    }
}
