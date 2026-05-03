import customtkinter as ctk

class data_window(ctk.CTkFrame):
    def __init__(self, master, db_file, on_back_callback, on_cancel_callback):
        super().__init__(master, fg_color="transparent")
        
        self.db_file = db_file
        self.on_back = on_back_callback       
        self.on_cancel = on_cancel_callback   

       
        self.header_container = ctk.CTkFrame(self, corner_radius=20, border_width=2, border_color="white", fg_color=("#2B2B2B", "#1A1A1A"))
        self.header_container.pack(pady=(20, 5), padx=40)
        self.header = ctk.CTkLabel(self.header_container, text="Potvrzení rezervace", font=ctk.CTkFont(size=32, weight="bold"), text_color="white")
        self.header.pack(padx=40, pady=10)

        self.info_container = ctk.CTkFrame(self, fg_color=("#2B2B2B", "#1A1A1A"), corner_radius=20, border_width=2, border_color="white")
        self.info_container.pack(pady=10, padx=40)

        self.data_label = ctk.CTkLabel(self.info_container, text="", font=ctk.CTkFont(size=20), justify="left")
        self.data_label.pack(padx=100, pady=60)

     
        self.back_and_delete_last = ctk.CTkButton(self, text="BACK TO EDIT", fg_color="gray", command=self.back_and_delete_last)
        self.back_and_delete_last.pack(pady=5)

       
        self.cancel_btn = ctk.CTkButton(self, text="CANCEL & NEW RESERVATION", fg_color="#cc0000", hover_color="#990000",
                                        command=self.delete_last_row)
        self.cancel_btn.pack(pady=20)
        self.exit_btn = ctk.CTkButton(self, text="EXIT APP", 
                               fg_color="#444444", hover_color="#333333",
                               command=master.destroy) 
        self.exit_btn.pack(pady=10)

    def load_row(self):
        try:
            with open(self.db_file, "r", encoding="utf-8") as file:
                rows = file.readlines()
            
            if len(rows) > 0:
                data = rows[-1].strip().split(",")
                
                final_text = (
                    f"Name: {data[0]} {data[1]}\n\n"
                    f"Email: {data[2]}\n\n"
                    f"Phone: {data[3]}\n\n"
                    f"Date: {data[5]}\n\n"
                    f"Time: {data[6]}\n\n"
                    f"Number of People: {data[4]}\n\n"
                    f"Table: {data[7]}"
                    
                )
                self.data_label.configure(text=final_text)
        except Exception as e:
            self.data_label.configure(text=f"Error: {e}")

    def delete_last_row(self):
        """Smaže poslední řádek ze souboru a zavolá reset formuláře"""
        try:
            with open(self.db_file, "r", encoding="utf-8") as f:
                rows = f.readlines()
            
            if rows:
              
                with open(self.db_file, "w", encoding="utf-8") as f:
                    f.writelines(rows[:-1])
            
         
            self.on_cancel()
        except Exception as e:
            print(f"Chyba při mazání: {e}")


    def back_and_delete_last(self):
    
         
            file = open(self.db_file, "r", encoding="utf-8")
            rows = file.readlines()
            file.close()

            if rows:
                file = open(self.db_file, "w", encoding="utf-8")
                file.writelines(rows[:-1])
                file.close()
            
            self.on_back()
            
       