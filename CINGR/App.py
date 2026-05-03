import customtkinter as ctk
from PIL import Image
from RezervationWin import reservation_window
from DataWin import data_window
from InfoWin import info_window
ctk.set_appearance_mode("Dark")
class App(ctk.CTk):
    def __init__(self):
        super().__init__()
        self.title("PUB System")
        self.geometry("1920x1080")
        self.db_file = "rezervace.txt"
       

        
        try:
            img = Image.open("PUB.jpg")
            self.bg_img = ctk.CTkImage(img, size=(1920, 1080))
            ctk.CTkLabel(self, text="", image=self.bg_img).place(relwidth=1, relheight=1)
        except: print("Obrázek nenalezen")

        self.info_scene = info_window(self, self.go_to_reservation)
        self.res_scene = reservation_window(self, self.db_file, self.go_to_list, self.go_back_to_info)
        self.data_scene = data_window(self, self.db_file, self.go_back, self.cancel_and_clear)

        self.info_scene.place(relx=0.5, rely=0.5, anchor="center")
        

    def go_back_to_info(self):
        self.res_scene.place_forget()
        self.info_scene.place(relx=0.5, rely=0.5, anchor="center")

    def go_to_list(self):
        self.res_scene.place_forget()
        self.data_scene.load_row()
        self.data_scene.place(relx=0.5, rely=0.5, anchor="center")

    def go_back(self):
        self.data_scene.place_forget()
        self.res_scene.place(relx=0.5, rely=0.5, anchor="center")
    
    def go_to_reservation(self):
        self.info_scene.place_forget()
        self.res_scene.place(relx=0.5, rely=0.5, anchor="center")


    def cancel_and_clear(self):
        """Smaže data z formuláře a vrátí se zpět"""
       
        try:
            self.res_scene.name_field.entry.delete(0, 'end')
            self.res_scene.surname_field.entry.delete(0, 'end')
            self.res_scene.email_field.entry.delete(0, 'end')
            self.res_scene.phone_field.entry.delete(0, 'end')
         
            self.res_scene.selected_table_num = None
            self.res_scene.refresh_map() 
        except:
            pass
            
      
        self.data_scene.place_forget()
        self.res_scene.place(relx=0.5, rely=0.5, anchor="center")

if __name__ == "__main__":
    app = App()
    app.mainloop()
