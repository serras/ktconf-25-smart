## Stability

Reading **twice** must return the same value **always**

### Reading twice

- No `var`, as they may indeed change
- No custom getter, since we cannot guarantee to return the same value
- Delegated properties effectively work as custom getter

### Now and for always

- No `open`, `abstract`, or `expect`
- Only in your own module, as dependencies may change behavior unexpectedly

<br />

[Let's go back and defeat the boss](src/main/kotlin/ktconf/10-final-boss.kt)