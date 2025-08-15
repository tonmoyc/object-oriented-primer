1. Check if you have an SSH key:  
   Run in terminal:
   ```
   ls ~/.ssh/id_rsa.pub
   ```
   If not found, generate one:
   ```
   ssh-keygen -t rsa -b 4096 -C "your_email@example.com"
   ```

2. Add your SSH key to the ssh-agent:
   ```
   eval $(ssh-agent -s)
   ssh-add ~/.ssh/id_rsa
   ```

3. Add your public key to GitHub:  
   Copy your key:
   ```
   cat ~/.ssh/id_rsa.pub
   ```
   Go to GitHub > Settings > SSH and GPG keys > New SSH key, and paste it.

4. Test connection:
   ```
   ssh -T git@github.com
   ```