# Tinkers Luck Cap

适用于 Minecraft 1.12.2 的匠魂附属。它可以调整匠魂幸运强化的等级上限，让工具获得更高等级的时运和抢夺，并在物品提示中显示高等级的罗马数字。

## 前置和版本

| 前置 | 版本 |
| --- | --- |
| Tinkers’ Construct（匠魂） | 2.13.0.183 |
| MixinBooter | 10.7 |
| Mantle | 1.3.3.55 |

## 配置

未安装 Tinkers' Modifier Modifier（TMM）时，编辑游戏实例下的 `config/tinkersluckcap.cfg`。默认上限是 **3**，允许设置 **1–255**。保存后重启游戏或服务端使配置生效。

```properties
general {
    I:maxLuckLevel=3
}
```

同时安装 Tinkers' Modifier Modifier（TMM）时，在 `config/tconmodmod.json` 里用 `max_level` 设置 `luck` 的上限。这个上限同时用于装配台强化、时运和抢夺。TMM 未设置 `luck` 的上限时，使用匠魂默认的 3 级。
