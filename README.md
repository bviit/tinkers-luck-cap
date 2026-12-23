# Tinkers Luck Cap

适用于 Minecraft 1.12.2 的匠魂附属。它可以调整匠魂幸运强化的等级上限，让工具获得更高等级的时运和抢夺，并在物品提示中显示高等级的罗马数字。

## 前置和版本

| 前置 | 版本 |
| --- | --- |
| Minecraft | 1.12.2 |
| Forge | 用 14.23.5.2859 构建，在 14.23.5.2864 上验证过客户端启动 |
| Tinkers’ Construct（匠魂） | 2.13.0.183，Mod 声明的最低版本 |
| MixinBooter | 10.7，Mod 声明的最低版本 |
| Mantle | 1.3.3.55，测试客户端使用的匠魂前置 |

## 安装

1. 从 [GitHub Releases](https://github.com/bviit/tinkers-luck-cap/releases) 下载 `tinkersluckcap-*.jar`。
2. 安装 Forge，将匠魂、Mantle、MixinBooter 和本 Mod 的 JAR 放入该游戏实例的 `mods` 目录。
3. 启动游戏。

## 配置

未安装 Tinkers' Modifier Modifier（TMM）时，编辑游戏实例下的 `config/tinkersluckcap.cfg`。默认上限是 **3**，允许设置 **1–255**。保存后重启游戏或服务端使配置生效。

```properties
general {
    I:maxLuckLevel=3
}
```

同时安装 Tinkers' Modifier Modifier（TMM）时，在 `config/tconmodmod.json` 里用 `max_level` 设置 `luck` 的上限。这个上限同时用于装配台强化、时运和抢夺。TMM 未设置 `luck` 的上限时，使用匠魂默认的 3 级。
